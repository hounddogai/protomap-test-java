package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientSweepPolicyTest {
    @Test
    void startsInNew() {
        LenientSweepPolicy item = LenientSweepPolicies.newLenientSweepPolicy("code-584", "title-156");
        assertEquals(LenientSweepPolicyStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        LenientSweepPolicy item = LenientSweepPolicies.newLenientSweepPolicy("code-584", "title-156");
        try {
            item.moveTo(LenientSweepPolicyStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientSweepPolicyStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientSweepPolicy item = LenientSweepPolicies.newLenientSweepPolicy("code-584", "title-156");
        item.setStatus(LenientSweepPolicyStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientSweepPolicyStatus.NEW), "move");
    }
}
