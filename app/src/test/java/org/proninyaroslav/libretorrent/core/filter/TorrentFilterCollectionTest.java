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

package org.proninyaroslav.libretorrent.core.filter;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.proninyaroslav.libretorrent.core.model.data.TorrentInfo;
import org.proninyaroslav.libretorrent.core.model.data.TorrentStateCode;

public class TorrentFilterCollectionTest
{
    private static TorrentInfo makeInfo(TorrentStateCode stateCode, long receivedBytes, long totalBytes)
    {
        TorrentInfo info = new TorrentInfo("id");
        info.stateCode = stateCode;
        info.receivedBytes = receivedBytes;
        info.totalBytes = totalBytes;
        return info;
    }

    @Test
    public void statusDownloadedMatchesFinishedEvenForPartialDownloads() throws Throwable
    {
        TorrentFilter filter = TorrentFilterCollection.statusDownloaded();

        assertTrue(filter.test(makeInfo(TorrentStateCode.FINISHED, 50L, 100L)));
        assertTrue(filter.test(makeInfo(TorrentStateCode.SEEDING, 50L, 100L)));
        assertTrue(filter.test(makeInfo(TorrentStateCode.PAUSED, 100L, 100L)));
        assertFalse(filter.test(makeInfo(TorrentStateCode.PAUSED, 50L, 100L)));
        assertFalse(filter.test(makeInfo(TorrentStateCode.DOWNLOADING, 50L, 100L)));
    }
}
