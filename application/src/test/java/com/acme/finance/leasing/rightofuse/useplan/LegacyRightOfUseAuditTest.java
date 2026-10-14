package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyRightOfUseAuditTest {
    @Test
    void startsInOpen() {
        LegacyRightOfUseAudit item = LegacyRightOfUseAudits.newLegacyRightOfUseAudit("code-453", "label-937");
        assertEquals(LegacyRightOfUseAuditStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        LegacyRightOfUseAudit item = LegacyRightOfUseAudits.newLegacyRightOfUseAudit("code-453", "label-937");
        try {
            item.moveTo(LegacyRightOfUseAuditStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyRightOfUseAuditStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LegacyRightOfUseAudit item = LegacyRightOfUseAudits.newLegacyRightOfUseAudit("code-453", "label-937");
        item.setStatus(LegacyRightOfUseAuditStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyRightOfUseAuditStatus.OPEN), "move");
    }
}
