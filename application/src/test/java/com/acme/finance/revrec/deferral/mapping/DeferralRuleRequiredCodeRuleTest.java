package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralRuleRequiredCodeRule rule = new DeferralRuleRequiredCodeRule("deferral rule needs a value");
        DeferralRule item = DeferralRules.newDeferralRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
