package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepPolicyTest {
    @Test
    void startsInDraft() {
        SweepPolicy item = SweepPolicies.newSweepPolicy("code-438", "label-944");
        assertEquals(SweepPolicyStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        SweepPolicy item = SweepPolicies.newSweepPolicy("code-438", "label-944");
        try {
            item.moveTo(SweepPolicyStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepPolicyStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SweepPolicy item = SweepPolicies.newSweepPolicy("code-438", "label-944");
        item.setStatus(SweepPolicyStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepPolicyStatus.DRAFT), "move");
    }
}
