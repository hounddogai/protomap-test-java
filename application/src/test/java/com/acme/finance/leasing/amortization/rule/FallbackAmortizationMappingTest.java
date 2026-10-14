package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackAmortizationMappingTest {
    @Test
    void startsInProposed() {
        FallbackAmortizationMapping item = FallbackAmortizationMappings.newFallbackAmortizationMapping("code-233", "label-175");
        assertEquals(FallbackAmortizationMappingStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FallbackAmortizationMapping item = FallbackAmortizationMappings.newFallbackAmortizationMapping("code-233", "label-175");
        try {
            item.moveTo(FallbackAmortizationMappingStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackAmortizationMappingStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackAmortizationMapping item = FallbackAmortizationMappings.newFallbackAmortizationMapping("code-233", "label-175");
        item.setStatus(FallbackAmortizationMappingStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackAmortizationMappingStatus.PROPOSED), "move");
    }
}
