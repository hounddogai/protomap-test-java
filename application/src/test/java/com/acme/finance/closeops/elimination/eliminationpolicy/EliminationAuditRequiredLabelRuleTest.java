package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationAuditRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        EliminationAuditRequiredLabelRule rule = new EliminationAuditRequiredLabelRule("elimination audit needs a value");
        EliminationAudit item = EliminationAudits.newEliminationAudit("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
