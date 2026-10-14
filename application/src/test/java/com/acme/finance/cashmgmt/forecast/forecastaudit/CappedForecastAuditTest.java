package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedForecastAuditTest {
    @Test
    void startsInProposed() {
        CappedForecastAudit item = CappedForecastAudits.newCappedForecastAudit("code-866", "name-906");
        assertEquals(CappedForecastAuditStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CappedForecastAudit item = CappedForecastAudits.newCappedForecastAudit("code-866", "name-906");
        try {
            item.moveTo(CappedForecastAuditStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedForecastAuditStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CappedForecastAudit item = CappedForecastAudits.newCappedForecastAudit("code-866", "name-906");
        item.setStatus(CappedForecastAuditStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedForecastAuditStatus.PROPOSED), "move");
    }
}
