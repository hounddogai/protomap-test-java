package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAmortizationProfileTest {
    @Test
    void startsInOpen() {
        RegionalAmortizationProfile item = RegionalAmortizationProfiles.newRegionalAmortizationProfile("code-733", "name-553");
        assertEquals(RegionalAmortizationProfileStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        RegionalAmortizationProfile item = RegionalAmortizationProfiles.newRegionalAmortizationProfile("code-733", "name-553");
        try {
            item.moveTo(RegionalAmortizationProfileStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalAmortizationProfileStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RegionalAmortizationProfile item = RegionalAmortizationProfiles.newRegionalAmortizationProfile("code-733", "name-553");
        item.setStatus(RegionalAmortizationProfileStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalAmortizationProfileStatus.OPEN), "move");
    }
}
