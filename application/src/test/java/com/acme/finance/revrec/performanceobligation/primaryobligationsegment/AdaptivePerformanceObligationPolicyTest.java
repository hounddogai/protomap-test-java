package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePerformanceObligationPolicyTest {
    @Test
    void startsInCreated() {
        AdaptivePerformanceObligationPolicy item = AdaptivePerformanceObligationPolicies.newAdaptivePerformanceObligationPolicy("code-47", "label-61");
        assertEquals(AdaptivePerformanceObligationPolicyStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        AdaptivePerformanceObligationPolicy item = AdaptivePerformanceObligationPolicies.newAdaptivePerformanceObligationPolicy("code-47", "label-61");
        try {
            item.moveTo(AdaptivePerformanceObligationPolicyStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptivePerformanceObligationPolicyStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptivePerformanceObligationPolicy item = AdaptivePerformanceObligationPolicies.newAdaptivePerformanceObligationPolicy("code-47", "label-61");
        item.setStatus(AdaptivePerformanceObligationPolicyStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptivePerformanceObligationPolicyStatus.CREATED), "move");
    }
}
