package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastAuditTest {
    @Test
    void startsInOpen() {
        ForecastAudit item = ForecastAudits.newForecastAudit("code-629", "title-401");
        assertEquals(ForecastAuditStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        ForecastAudit item = ForecastAudits.newForecastAudit("code-629", "title-401");
        try {
            item.moveTo(ForecastAuditStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastAuditStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ForecastAudit item = ForecastAudits.newForecastAudit("code-629", "title-401");
        item.setStatus(ForecastAuditStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastAuditStatus.OPEN), "move");
    }
}
