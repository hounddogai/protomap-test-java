package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingPolicyTest {
    @Test
    void startsInNew() {
        WithholdingPolicy item = WithholdingPolicies.newWithholdingPolicy("code-734", "label-590");
        assertEquals(WithholdingPolicyStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        WithholdingPolicy item = WithholdingPolicies.newWithholdingPolicy("code-734", "label-590");
        try {
            item.moveTo(WithholdingPolicyStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingPolicyStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WithholdingPolicy item = WithholdingPolicies.newWithholdingPolicy("code-734", "label-590");
        item.setStatus(WithholdingPolicyStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingPolicyStatus.NEW), "move");
    }
}
