package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnPolicySegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        TaxReturnPolicySegmentLengthRule rule = new TaxReturnPolicySegmentLengthRule(1000);
        TaxReturnPolicy item = TaxReturnPolicies.newTaxReturnPolicy("x", "y");
        item.setSegment("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
