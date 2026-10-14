package com.acme.finance.taxops.withholding.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingRollupTest {
    @Test
    void startsInProposed() {
        WithholdingRollup item = WithholdingRollups.newWithholdingRollup("code-277", "title-61");
        assertEquals(WithholdingRollupStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        WithholdingRollup item = WithholdingRollups.newWithholdingRollup("code-277", "title-61");
        try {
            item.moveTo(WithholdingRollupStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingRollupStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WithholdingRollup item = WithholdingRollups.newWithholdingRollup("code-277", "title-61");
        item.setStatus(WithholdingRollupStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingRollupStatus.PROPOSED), "move");
    }
}
