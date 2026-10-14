package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRightOfUseRecordTest {
    @Test
    void startsInProposed() {
        RollingRightOfUseRecord item = RollingRightOfUseRecords.newRollingRightOfUseRecord("code-125", "title-846");
        assertEquals(RollingRightOfUseRecordStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RollingRightOfUseRecord item = RollingRightOfUseRecords.newRollingRightOfUseRecord("code-125", "title-846");
        try {
            item.moveTo(RollingRightOfUseRecordStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingRightOfUseRecordStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingRightOfUseRecord item = RollingRightOfUseRecords.newRollingRightOfUseRecord("code-125", "title-846");
        item.setStatus(RollingRightOfUseRecordStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingRightOfUseRecordStatus.PROPOSED), "move");
    }
}
