package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingTargetTest {
    @Test
    void startsInCreated() {
        WithholdingTarget item = WithholdingTargets.newWithholdingTarget("code-906", "name-30");
        assertEquals(WithholdingTargetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        WithholdingTarget item = WithholdingTargets.newWithholdingTarget("code-906", "name-30");
        try {
            item.moveTo(WithholdingTargetStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingTargetStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        WithholdingTarget item = WithholdingTargets.newWithholdingTarget("code-906", "name-30");
        item.setStatus(WithholdingTargetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingTargetStatus.CREATED), "move");
    }
}
