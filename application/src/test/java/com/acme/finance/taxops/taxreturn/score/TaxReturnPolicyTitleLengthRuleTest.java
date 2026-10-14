package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnPolicyTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TaxReturnPolicyTitleLengthRule rule = new TaxReturnPolicyTitleLengthRule(255);
        TaxReturnPolicy item = TaxReturnPolicies.newTaxReturnPolicy("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
