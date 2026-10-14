package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationTierTest {
    @Test
    void startsInOpen() {
        AmortizationTier item = AmortizationTiers.newAmortizationTier("code-873", "label-881");
        assertEquals(AmortizationTierStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        AmortizationTier item = AmortizationTiers.newAmortizationTier("code-873", "label-881");
        try {
            item.moveTo(AmortizationTierStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationTierStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AmortizationTier item = AmortizationTiers.newAmortizationTier("code-873", "label-881");
        item.setStatus(AmortizationTierStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationTierStatus.OPEN), "move");
    }
}
