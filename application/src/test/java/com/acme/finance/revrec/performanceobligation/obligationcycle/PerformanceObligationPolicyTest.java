package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationPolicyTest {
    @Test
    void startsInOpen() {
        PerformanceObligationPolicy item = PerformanceObligationPolicies.newPerformanceObligationPolicy("code-22", "name-537");
        assertEquals(PerformanceObligationPolicyStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PerformanceObligationPolicy item = PerformanceObligationPolicies.newPerformanceObligationPolicy("code-22", "name-537");
        try {
            item.moveTo(PerformanceObligationPolicyStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationPolicyStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PerformanceObligationPolicy item = PerformanceObligationPolicies.newPerformanceObligationPolicy("code-22", "name-537");
        item.setStatus(PerformanceObligationPolicyStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationPolicyStatus.OPEN), "move");
    }
}
