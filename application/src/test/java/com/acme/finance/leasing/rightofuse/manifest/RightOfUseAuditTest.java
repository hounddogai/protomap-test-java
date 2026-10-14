package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseAuditTest {
    @Test
    void startsInProposed() {
        RightOfUseAudit item = RightOfUseAudits.newRightOfUseAudit("code-861", "name-691");
        assertEquals(RightOfUseAuditStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        RightOfUseAudit item = RightOfUseAudits.newRightOfUseAudit("code-861", "name-691");
        try {
            item.moveTo(RightOfUseAuditStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseAuditStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RightOfUseAudit item = RightOfUseAudits.newRightOfUseAudit("code-861", "name-691");
        item.setStatus(RightOfUseAuditStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseAuditStatus.PROPOSED), "move");
    }
}
