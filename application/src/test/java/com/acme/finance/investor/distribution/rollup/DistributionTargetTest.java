package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionTargetTest {
    @Test
    void startsInDraft() {
        DistributionTarget item = DistributionTargets.newDistributionTarget("code-795", "title-303");
        assertEquals(DistributionTargetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        DistributionTarget item = DistributionTargets.newDistributionTarget("code-795", "title-303");
        try {
            item.moveTo(DistributionTargetStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionTargetStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DistributionTarget item = DistributionTargets.newDistributionTarget("code-795", "title-303");
        item.setStatus(DistributionTargetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionTargetStatus.DRAFT), "move");
    }
}
