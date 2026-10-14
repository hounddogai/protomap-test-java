package com.acme.finance.spendctl.approvalchain.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainScheduleTest {
    @Test
    void startsInOpen() {
        ApprovalChainSchedule item = ApprovalChainSchedules.newApprovalChainSchedule("code-193", "title-103");
        assertEquals(ApprovalChainScheduleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        ApprovalChainSchedule item = ApprovalChainSchedules.newApprovalChainSchedule("code-193", "title-103");
        try {
            item.moveTo(ApprovalChainScheduleStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainScheduleStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ApprovalChainSchedule item = ApprovalChainSchedules.newApprovalChainSchedule("code-193", "title-103");
        item.setStatus(ApprovalChainScheduleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainScheduleStatus.OPEN), "move");
    }
}
