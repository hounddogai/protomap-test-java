package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalRightOfUseAuditTest {
    @Test
    void startsInDraft() {
        SeasonalRightOfUseAudit item = SeasonalRightOfUseAudits.newSeasonalRightOfUseAudit("code-807", "label-623");
        assertEquals(SeasonalRightOfUseAuditStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        SeasonalRightOfUseAudit item = SeasonalRightOfUseAudits.newSeasonalRightOfUseAudit("code-807", "label-623");
        try {
            item.moveTo(SeasonalRightOfUseAuditStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalRightOfUseAuditStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SeasonalRightOfUseAudit item = SeasonalRightOfUseAudits.newSeasonalRightOfUseAudit("code-807", "label-623");
        item.setStatus(SeasonalRightOfUseAuditStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalRightOfUseAuditStatus.DRAFT), "move");
    }
}
