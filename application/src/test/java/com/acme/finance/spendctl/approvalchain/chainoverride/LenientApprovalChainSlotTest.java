package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientApprovalChainSlotTest {
    @Test
    void startsInDraft() {
        LenientApprovalChainSlot item = LenientApprovalChainSlots.newLenientApprovalChainSlot("code-529", "label-841");
        assertEquals(LenientApprovalChainSlotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        LenientApprovalChainSlot item = LenientApprovalChainSlots.newLenientApprovalChainSlot("code-529", "label-841");
        try {
            item.moveTo(LenientApprovalChainSlotStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientApprovalChainSlotStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LenientApprovalChainSlot item = LenientApprovalChainSlots.newLenientApprovalChainSlot("code-529", "label-841");
        item.setStatus(LenientApprovalChainSlotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientApprovalChainSlotStatus.DRAFT), "move");
    }
}
