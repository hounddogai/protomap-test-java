package com.acme.finance.investor.nav.navoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalNavMappingTest {
    @Test
    void startsInIdle() {
        SeasonalNavMapping item = SeasonalNavMappings.newSeasonalNavMapping("code-486", "title-159");
        assertEquals(SeasonalNavMappingStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        SeasonalNavMapping item = SeasonalNavMappings.newSeasonalNavMapping("code-486", "title-159");
        try {
            item.moveTo(SeasonalNavMappingStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalNavMappingStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalNavMapping item = SeasonalNavMappings.newSeasonalNavMapping("code-486", "title-159");
        item.setStatus(SeasonalNavMappingStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalNavMappingStatus.IDLE), "move");
    }
}
