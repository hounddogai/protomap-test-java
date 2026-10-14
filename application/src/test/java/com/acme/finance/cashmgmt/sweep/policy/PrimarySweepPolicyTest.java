package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySweepPolicyTest {
    @Test
    void startsInRequested() {
        PrimarySweepPolicy item = PrimarySweepPolicies.newPrimarySweepPolicy("code-998", "label-543");
        assertEquals(PrimarySweepPolicyStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        PrimarySweepPolicy item = PrimarySweepPolicies.newPrimarySweepPolicy("code-998", "label-543");
        try {
            item.moveTo(PrimarySweepPolicyStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimarySweepPolicyStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimarySweepPolicy item = PrimarySweepPolicies.newPrimarySweepPolicy("code-998", "label-543");
        item.setStatus(PrimarySweepPolicyStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimarySweepPolicyStatus.REQUESTED), "move");
    }
}
