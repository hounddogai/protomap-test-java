package com.acme.finance.leasing.rightofuse.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalRightOfUseMappingTest {
    @Test
    void startsInDraft() {
        RegionalRightOfUseMapping item = RegionalRightOfUseMappings.newRegionalRightOfUseMapping("code-638", "label-949");
        assertEquals(RegionalRightOfUseMappingStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        RegionalRightOfUseMapping item = RegionalRightOfUseMappings.newRegionalRightOfUseMapping("code-638", "label-949");
        try {
            item.moveTo(RegionalRightOfUseMappingStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalRightOfUseMappingStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalRightOfUseMapping item = RegionalRightOfUseMappings.newRegionalRightOfUseMapping("code-638", "label-949");
        item.setStatus(RegionalRightOfUseMappingStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalRightOfUseMappingStatus.DRAFT), "move");
    }
}
