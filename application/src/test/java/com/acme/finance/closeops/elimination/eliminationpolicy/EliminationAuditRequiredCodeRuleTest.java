package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        EliminationAuditRequiredCodeRule rule = new EliminationAuditRequiredCodeRule("elimination audit needs this field");
        EliminationAudit item = EliminationAudits.newEliminationAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
