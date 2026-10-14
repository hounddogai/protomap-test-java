package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTaxLotGroupTest {
    @Test
    void startsInDraft() {
        DefaultTaxLotGroup item = DefaultTaxLotGroups.newDefaultTaxLotGroup("code-581", "label-204");
        assertEquals(DefaultTaxLotGroupStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        DefaultTaxLotGroup item = DefaultTaxLotGroups.newDefaultTaxLotGroup("code-581", "label-204");
        try {
            item.moveTo(DefaultTaxLotGroupStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultTaxLotGroupStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DefaultTaxLotGroup item = DefaultTaxLotGroups.newDefaultTaxLotGroup("code-581", "label-204");
        item.setStatus(DefaultTaxLotGroupStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultTaxLotGroupStatus.DRAFT), "move");
    }
}
