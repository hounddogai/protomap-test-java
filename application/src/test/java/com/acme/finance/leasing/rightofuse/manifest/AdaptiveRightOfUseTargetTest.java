package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRightOfUseTargetTest {
    @Test
    void startsInDraft() {
        AdaptiveRightOfUseTarget item = AdaptiveRightOfUseTargets.newAdaptiveRightOfUseTarget("code-980", "label-531");
        assertEquals(AdaptiveRightOfUseTargetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        AdaptiveRightOfUseTarget item = AdaptiveRightOfUseTargets.newAdaptiveRightOfUseTarget("code-980", "label-531");
        try {
            item.moveTo(AdaptiveRightOfUseTargetStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveRightOfUseTargetStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AdaptiveRightOfUseTarget item = AdaptiveRightOfUseTargets.newAdaptiveRightOfUseTarget("code-980", "label-531");
        item.setStatus(AdaptiveRightOfUseTargetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveRightOfUseTargetStatus.DRAFT), "move");
    }
}
