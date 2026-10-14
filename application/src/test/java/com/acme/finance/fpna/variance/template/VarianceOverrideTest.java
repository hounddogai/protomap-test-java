package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceOverrideTest {
    @Test
    void startsInDraft() {
        VarianceOverride item = VarianceOverrides.newVarianceOverride("code-245", "title-128");
        assertEquals(VarianceOverrideStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        VarianceOverride item = VarianceOverrides.newVarianceOverride("code-245", "title-128");
        try {
            item.moveTo(VarianceOverrideStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceOverrideStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        VarianceOverride item = VarianceOverrides.newVarianceOverride("code-245", "title-128");
        item.setStatus(VarianceOverrideStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceOverrideStatus.DRAFT), "move");
    }
}
