package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastTierTest {
    @Test
    void startsInProposed() {
        ForecastTier item = ForecastTiers.newForecastTier("code-209", "title-650");
        assertEquals(ForecastTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ForecastTier item = ForecastTiers.newForecastTier("code-209", "title-650");
        try {
            item.moveTo(ForecastTierStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastTierStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ForecastTier item = ForecastTiers.newForecastTier("code-209", "title-650");
        item.setStatus(ForecastTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastTierStatus.PROPOSED), "move");
    }
}
