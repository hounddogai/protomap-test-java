package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PolicyBreachAuditRequiredCodeRule rule = new PolicyBreachAuditRequiredCodeRule("policy breach audit needs a value");
        PolicyBreachAudit item = PolicyBreachAudits.newPolicyBreachAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
