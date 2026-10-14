package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanBundleTest {
    @Test
    void startsInRequested() {
        FallbackHeadcountPlanBundle item = FallbackHeadcountPlanBundles.newFallbackHeadcountPlanBundle("code-686", "name-194");
        assertEquals(FallbackHeadcountPlanBundleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        FallbackHeadcountPlanBundle item = FallbackHeadcountPlanBundles.newFallbackHeadcountPlanBundle("code-686", "name-194");
        try {
            item.moveTo(FallbackHeadcountPlanBundleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackHeadcountPlanBundleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FallbackHeadcountPlanBundle item = FallbackHeadcountPlanBundles.newFallbackHeadcountPlanBundle("code-686", "name-194");
        item.setStatus(FallbackHeadcountPlanBundleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackHeadcountPlanBundleStatus.REQUESTED), "move");
    }
}
