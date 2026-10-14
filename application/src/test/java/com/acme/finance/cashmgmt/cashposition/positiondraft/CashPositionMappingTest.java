package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionMappingTest {
    @Test
    void startsInProposed() {
        CashPositionMapping item = CashPositionMappings.newCashPositionMapping("code-821", "title-486");
        assertEquals(CashPositionMappingStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        CashPositionMapping item = CashPositionMappings.newCashPositionMapping("code-821", "title-486");
        try {
            item.moveTo(CashPositionMappingStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionMappingStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CashPositionMapping item = CashPositionMappings.newCashPositionMapping("code-821", "title-486");
        item.setStatus(CashPositionMappingStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionMappingStatus.PROPOSED), "move");
    }
}
