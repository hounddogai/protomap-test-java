package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalTaxReturnPolicyRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        GlobalTaxReturnPolicyRequiredNameRule rule = new GlobalTaxReturnPolicyRequiredNameRule("global tax return policy needs a value");
        GlobalTaxReturnPolicy item = GlobalTaxReturnPolicies.newGlobalTaxReturnPolicy("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
