package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCovenantAuditRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        PrimaryCovenantAuditRequiredDescriptionRule rule = new PrimaryCovenantAuditRequiredDescriptionRule("primary covenant audit needs a value");
        PrimaryCovenantAudit item = PrimaryCovenantAudits.newPrimaryCovenantAudit("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
