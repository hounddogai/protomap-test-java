package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultSpendLimitForecastTest {
    @Test
    void startsInProposed() {
        DefaultSpendLimitForecast item = DefaultSpendLimitForecasts.newDefaultSpendLimitForecast("code-342", "name-451");
        assertEquals(DefaultSpendLimitForecastStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DefaultSpendLimitForecast item = DefaultSpendLimitForecasts.newDefaultSpendLimitForecast("code-342", "name-451");
        try {
            item.moveTo(DefaultSpendLimitForecastStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultSpendLimitForecastStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DefaultSpendLimitForecast item = DefaultSpendLimitForecasts.newDefaultSpendLimitForecast("code-342", "name-451");
        item.setStatus(DefaultSpendLimitForecastStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultSpendLimitForecastStatus.PROPOSED), "move");
    }
}
