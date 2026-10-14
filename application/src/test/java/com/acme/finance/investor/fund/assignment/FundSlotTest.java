package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundSlotTest {
    @Test
    void startsInProposed() {
        FundSlot item = FundSlots.newFundSlot("code-678", "name-189");
        assertEquals(FundSlotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FundSlot item = FundSlots.newFundSlot("code-678", "name-189");
        try {
            item.moveTo(FundSlotStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundSlotStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FundSlot item = FundSlots.newFundSlot("code-678", "name-189");
        item.setStatus(FundSlotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundSlotStatus.PROPOSED), "move");
    }
}
