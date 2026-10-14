package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAmortizationProfileTest {
    @Test
    void startsInOpen() {
        ManualAmortizationProfile item = ManualAmortizationProfiles.newManualAmortizationProfile("code-790", "label-531");
        assertEquals(ManualAmortizationProfileStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ManualAmortizationProfile item = ManualAmortizationProfiles.newManualAmortizationProfile("code-790", "label-531");
        try {
            item.moveTo(ManualAmortizationProfileStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualAmortizationProfileStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ManualAmortizationProfile item = ManualAmortizationProfiles.newManualAmortizationProfile("code-790", "label-531");
        item.setStatus(ManualAmortizationProfileStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualAmortizationProfileStatus.OPEN), "move");
    }
}
