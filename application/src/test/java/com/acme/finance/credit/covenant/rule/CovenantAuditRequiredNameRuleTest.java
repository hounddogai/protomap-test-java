package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantAuditRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CovenantAuditRequiredNameRule rule = new CovenantAuditRequiredNameRule("covenant audit needs an entry");
        CovenantAudit item = CovenantAudits.newCovenantAudit("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
