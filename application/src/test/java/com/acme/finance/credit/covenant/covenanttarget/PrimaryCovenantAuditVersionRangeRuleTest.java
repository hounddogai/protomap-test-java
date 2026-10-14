package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCovenantAuditVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        PrimaryCovenantAuditVersionRangeRule rule = new PrimaryCovenantAuditVersionRangeRule(16, 64);
        PrimaryCovenantAudit item = PrimaryCovenantAudits.newPrimaryCovenantAudit("x", "y");
        item.setVersion(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
