package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAmortizationPolicyTest {
    @Test
    void startsInCreated() {
        LegacyAmortizationPolicy item = LegacyAmortizationPolicies.newLegacyAmortizationPolicy("code-236", "label-244");
        assertEquals(LegacyAmortizationPolicyStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LegacyAmortizationPolicy item = LegacyAmortizationPolicies.newLegacyAmortizationPolicy("code-236", "label-244");
        try {
            item.moveTo(LegacyAmortizationPolicyStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyAmortizationPolicyStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LegacyAmortizationPolicy item = LegacyAmortizationPolicies.newLegacyAmortizationPolicy("code-236", "label-244");
        item.setStatus(LegacyAmortizationPolicyStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyAmortizationPolicyStatus.CREATED), "move");
    }
}
