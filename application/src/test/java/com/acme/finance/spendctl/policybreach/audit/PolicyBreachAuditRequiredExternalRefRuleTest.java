package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachAuditRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        PolicyBreachAuditRequiredExternalRefRule rule = new PolicyBreachAuditRequiredExternalRefRule("policy breach audit needs this field");
        PolicyBreachAudit item = PolicyBreachAudits.newPolicyBreachAudit("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
