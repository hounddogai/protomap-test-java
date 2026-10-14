package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachForecastTest {
    @Test
    void startsInOpen() {
        LenientPolicyBreachForecast item = LenientPolicyBreachForecasts.newLenientPolicyBreachForecast("code-894", "label-864");
        assertEquals(LenientPolicyBreachForecastStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        LenientPolicyBreachForecast item = LenientPolicyBreachForecasts.newLenientPolicyBreachForecast("code-894", "label-864");
        try {
            item.moveTo(LenientPolicyBreachForecastStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientPolicyBreachForecastStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LenientPolicyBreachForecast item = LenientPolicyBreachForecasts.newLenientPolicyBreachForecast("code-894", "label-864");
        item.setStatus(LenientPolicyBreachForecastStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientPolicyBreachForecastStatus.OPEN), "move");
    }
}
