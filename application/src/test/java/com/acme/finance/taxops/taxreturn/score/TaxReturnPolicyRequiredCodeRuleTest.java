package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxReturnPolicyRequiredCodeRule rule = new TaxReturnPolicyRequiredCodeRule("tax return policy needs this field");
        TaxReturnPolicy item = TaxReturnPolicies.newTaxReturnPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
