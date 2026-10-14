package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryForecastAgreementTest {
    @Test
    void startsInCreated() {
        PrimaryForecastAgreement item = PrimaryForecastAgreements.newPrimaryForecastAgreement("code-599", "name-564");
        assertEquals(PrimaryForecastAgreementStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PrimaryForecastAgreement item = PrimaryForecastAgreements.newPrimaryForecastAgreement("code-599", "name-564");
        try {
            item.moveTo(PrimaryForecastAgreementStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryForecastAgreementStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PrimaryForecastAgreement item = PrimaryForecastAgreements.newPrimaryForecastAgreement("code-599", "name-564");
        item.setStatus(PrimaryForecastAgreementStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryForecastAgreementStatus.CREATED), "move");
    }
}
