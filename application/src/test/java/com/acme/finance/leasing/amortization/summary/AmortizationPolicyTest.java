package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationPolicyTest {
    @Test
    void startsInOpen() {
        AmortizationPolicy item = AmortizationPolicies.newAmortizationPolicy("code-751", "name-284");
        assertEquals(AmortizationPolicyStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        AmortizationPolicy item = AmortizationPolicies.newAmortizationPolicy("code-751", "name-284");
        try {
            item.moveTo(AmortizationPolicyStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationPolicyStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AmortizationPolicy item = AmortizationPolicies.newAmortizationPolicy("code-751", "name-284");
        item.setStatus(AmortizationPolicyStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationPolicyStatus.OPEN), "move");
    }
}
