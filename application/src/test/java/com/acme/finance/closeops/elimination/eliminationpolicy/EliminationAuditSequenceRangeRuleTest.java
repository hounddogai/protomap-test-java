package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationAuditSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        EliminationAuditSequenceRangeRule rule = new EliminationAuditSequenceRangeRule(32, 80);
        EliminationAudit item = EliminationAudits.newEliminationAudit("x", "y");
        item.setSequence(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
