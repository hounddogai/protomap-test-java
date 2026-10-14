package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationAuditCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        EliminationAuditCapacityRangeRule rule = new EliminationAuditCapacityRangeRule(16, 80);
        EliminationAudit item = EliminationAudits.newEliminationAudit("x", "y");
        item.setCapacity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
