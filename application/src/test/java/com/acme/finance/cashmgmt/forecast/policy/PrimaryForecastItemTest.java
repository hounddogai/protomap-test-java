package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryForecastItemTest {
    @Test
    void startsInProposed() {
        PrimaryForecastItem item = PrimaryForecastItems.newPrimaryForecastItem("code-355", "label-87");
        assertEquals(PrimaryForecastItemStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PrimaryForecastItem item = PrimaryForecastItems.newPrimaryForecastItem("code-355", "label-87");
        try {
            item.moveTo(PrimaryForecastItemStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryForecastItemStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PrimaryForecastItem item = PrimaryForecastItems.newPrimaryForecastItem("code-355", "label-87");
        item.setStatus(PrimaryForecastItemStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryForecastItemStatus.PROPOSED), "move");
    }
}
