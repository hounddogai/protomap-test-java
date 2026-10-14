package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveSweepPolicyTest {
    @Test
    void startsInProposed() {
        AdaptiveSweepPolicy item = AdaptiveSweepPolicies.newAdaptiveSweepPolicy("code-791", "label-516");
        assertEquals(AdaptiveSweepPolicyStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        AdaptiveSweepPolicy item = AdaptiveSweepPolicies.newAdaptiveSweepPolicy("code-791", "label-516");
        try {
            item.moveTo(AdaptiveSweepPolicyStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveSweepPolicyStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AdaptiveSweepPolicy item = AdaptiveSweepPolicies.newAdaptiveSweepPolicy("code-791", "label-516");
        item.setStatus(AdaptiveSweepPolicyStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveSweepPolicyStatus.PROPOSED), "move");
    }
}
