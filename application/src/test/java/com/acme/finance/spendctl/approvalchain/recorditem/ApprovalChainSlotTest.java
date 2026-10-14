package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainSlotTest {
    @Test
    void startsInNew() {
        ApprovalChainSlot item = ApprovalChainSlots.newApprovalChainSlot("code-193", "name-628");
        assertEquals(ApprovalChainSlotStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ApprovalChainSlot item = ApprovalChainSlots.newApprovalChainSlot("code-193", "name-628");
        try {
            item.moveTo(ApprovalChainSlotStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainSlotStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ApprovalChainSlot item = ApprovalChainSlots.newApprovalChainSlot("code-193", "name-628");
        item.setStatus(ApprovalChainSlotStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainSlotStatus.NEW), "move");
    }
}
