package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyContractForecastTest {
    @Test
    void startsInProposed() {
        LegacyContractForecast item = LegacyContractForecasts.newLegacyContractForecast("code-704", "title-858");
        assertEquals(LegacyContractForecastStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LegacyContractForecast item = LegacyContractForecasts.newLegacyContractForecast("code-704", "title-858");
        try {
            item.moveTo(LegacyContractForecastStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyContractForecastStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LegacyContractForecast item = LegacyContractForecasts.newLegacyContractForecast("code-704", "title-858");
        item.setStatus(LegacyContractForecastStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyContractForecastStatus.PROPOSED), "move");
    }
}
