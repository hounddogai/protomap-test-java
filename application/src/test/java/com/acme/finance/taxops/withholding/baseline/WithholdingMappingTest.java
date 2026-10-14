package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingMappingTest {
    @Test
    void startsInProposed() {
        WithholdingMapping item = WithholdingMappings.newWithholdingMapping("code-872", "label-107");
        assertEquals(WithholdingMappingStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        WithholdingMapping item = WithholdingMappings.newWithholdingMapping("code-872", "label-107");
        try {
            item.moveTo(WithholdingMappingStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingMappingStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WithholdingMapping item = WithholdingMappings.newWithholdingMapping("code-872", "label-107");
        item.setStatus(WithholdingMappingStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingMappingStatus.PROPOSED), "move");
    }
}
