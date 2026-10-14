package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalForecastGroupTest {
    @Test
    void startsInPlanned() {
        RegionalForecastGroup item = RegionalForecastGroups.newRegionalForecastGroup("code-960", "title-77");
        assertEquals(RegionalForecastGroupStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        RegionalForecastGroup item = RegionalForecastGroups.newRegionalForecastGroup("code-960", "title-77");
        try {
            item.moveTo(RegionalForecastGroupStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalForecastGroupStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalForecastGroup item = RegionalForecastGroups.newRegionalForecastGroup("code-960", "title-77");
        item.setStatus(RegionalForecastGroupStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalForecastGroupStatus.PLANNED), "move");
    }
}
