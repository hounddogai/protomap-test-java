package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledForecastGroupTest {
    @Test
    void startsInOpen() {
        ScheduledForecastGroup item = ScheduledForecastGroups.newScheduledForecastGroup("code-788", "label-12");
        assertEquals(ScheduledForecastGroupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ScheduledForecastGroup item = ScheduledForecastGroups.newScheduledForecastGroup("code-788", "label-12");
        try {
            item.moveTo(ScheduledForecastGroupStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledForecastGroupStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ScheduledForecastGroup item = ScheduledForecastGroups.newScheduledForecastGroup("code-788", "label-12");
        item.setStatus(ScheduledForecastGroupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledForecastGroupStatus.OPEN), "move");
    }
}
