package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RenewalRuleRequiredCodeRule rule = new RenewalRuleRequiredCodeRule("renewal rule needs a value");
        RenewalRule item = RenewalRules.newRenewalRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
