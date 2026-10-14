package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainRecordTest {
    @Test
    void startsInNew() {
        ApprovalChainRecord item = ApprovalChainRecords.newApprovalChainRecord("code-133", "name-481");
        assertEquals(ApprovalChainRecordStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ApprovalChainRecord item = ApprovalChainRecords.newApprovalChainRecord("code-133", "name-481");
        try {
            item.moveTo(ApprovalChainRecordStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainRecordStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ApprovalChainRecord item = ApprovalChainRecords.newApprovalChainRecord("code-133", "name-481");
        item.setStatus(ApprovalChainRecordStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainRecordStatus.NEW), "move");
    }
}
