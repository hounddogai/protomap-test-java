package com.acme.finance.closeops.elimination.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientEliminationAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientEliminationAuditRequiredCodeRule rule = new LenientEliminationAuditRequiredCodeRule("lenient elimination audit needs a value");
        LenientEliminationAudit item = LenientEliminationAudits.newLenientEliminationAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
