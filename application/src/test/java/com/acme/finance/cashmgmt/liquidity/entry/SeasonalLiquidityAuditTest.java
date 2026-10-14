package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalLiquidityAuditTest {
    @Test
    void startsInCreated() {
        SeasonalLiquidityAudit item = SeasonalLiquidityAudits.newSeasonalLiquidityAudit("code-788", "name-912");
        assertEquals(SeasonalLiquidityAuditStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        SeasonalLiquidityAudit item = SeasonalLiquidityAudits.newSeasonalLiquidityAudit("code-788", "name-912");
        try {
            item.moveTo(SeasonalLiquidityAuditStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalLiquidityAuditStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SeasonalLiquidityAudit item = SeasonalLiquidityAudits.newSeasonalLiquidityAudit("code-788", "name-912");
        item.setStatus(SeasonalLiquidityAuditStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalLiquidityAuditStatus.CREATED), "move");
    }
}
