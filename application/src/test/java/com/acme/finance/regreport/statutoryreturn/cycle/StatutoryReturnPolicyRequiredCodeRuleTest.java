package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StatutoryReturnPolicyRequiredCodeRule rule = new StatutoryReturnPolicyRequiredCodeRule("statutory return policy needs a value");
        StatutoryReturnPolicy item = StatutoryReturnPolicies.newStatutoryReturnPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
