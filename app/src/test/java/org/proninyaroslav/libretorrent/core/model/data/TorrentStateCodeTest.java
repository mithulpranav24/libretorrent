/*
 * Copyright (C) 2026 Yaroslav Pronin <proninyaroslav@mail.ru>
 *
 * This file is part of LibreTorrent.
 *
 * LibreTorrent is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LibreTorrent is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LibreTorrent.  If not, see <http://www.gnu.org/licenses/>.
 */

package org.proninyaroslav.libretorrent.core.model.data;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TorrentStateCodeTest
{
    @Test
    public void pausedAndFinishedResolvesToFinished()
    {
        assertEquals(
                TorrentStateCode.FINISHED,
                TorrentStateCode.resolve(true, true, TorrentStateCode.SEEDING)
        );
        assertEquals(
                TorrentStateCode.FINISHED,
                TorrentStateCode.resolve(true, true, TorrentStateCode.FINISHED)
        );
    }

    @Test
    public void pausedAndNotFinishedResolvesToPaused()
    {
        assertEquals(
                TorrentStateCode.PAUSED,
                TorrentStateCode.resolve(true, false, TorrentStateCode.DOWNLOADING)
        );
    }

    @Test
    public void unpausedAndFinishedResolvesToSeeding()
    {
        assertEquals(
                TorrentStateCode.SEEDING,
                TorrentStateCode.resolve(false, true, TorrentStateCode.SEEDING)
        );
    }

    @Test
    public void activeDownloadResolvesToDownloading()
    {
        assertEquals(
                TorrentStateCode.DOWNLOADING,
                TorrentStateCode.resolve(false, false, TorrentStateCode.DOWNLOADING)
        );
    }
}
