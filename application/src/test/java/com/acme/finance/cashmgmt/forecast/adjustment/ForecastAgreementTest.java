package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastAgreementTest {
    @Test
    void startsInOpen() {
        ForecastAgreement item = ForecastAgreements.newForecastAgreement("code-276", "label-144");
        assertEquals(ForecastAgreementStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ForecastAgreement item = ForecastAgreements.newForecastAgreement("code-276", "label-144");
        try {
            item.moveTo(ForecastAgreementStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastAgreementStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ForecastAgreement item = ForecastAgreements.newForecastAgreement("code-276", "label-144");
        item.setStatus(ForecastAgreementStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastAgreementStatus.OPEN), "move");
    }
}
