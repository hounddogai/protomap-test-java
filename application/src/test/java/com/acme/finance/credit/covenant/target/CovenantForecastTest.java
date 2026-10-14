package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantForecastTest {
    @Test
    void startsInProposed() {
        CovenantForecast item = CovenantForecasts.newCovenantForecast("code-432", "title-710");
        assertEquals(CovenantForecastStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CovenantForecast item = CovenantForecasts.newCovenantForecast("code-432", "title-710");
        try {
            item.moveTo(CovenantForecastStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantForecastStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CovenantForecast item = CovenantForecasts.newCovenantForecast("code-432", "title-710");
        item.setStatus(CovenantForecastStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantForecastStatus.PROPOSED), "move");
    }
}
