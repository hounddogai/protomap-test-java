package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAccrualAuditTest {
    @Test
    void startsInCreated() {
        WeightedAccrualAudit item = WeightedAccrualAudits.newWeightedAccrualAudit("code-277", "label-656");
        assertEquals(WeightedAccrualAuditStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        WeightedAccrualAudit item = WeightedAccrualAudits.newWeightedAccrualAudit("code-277", "label-656");
        try {
            item.moveTo(WeightedAccrualAuditStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedAccrualAuditStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        WeightedAccrualAudit item = WeightedAccrualAudits.newWeightedAccrualAudit("code-277", "label-656");
        item.setStatus(WeightedAccrualAuditStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedAccrualAuditStatus.CREATED), "move");
    }
}
