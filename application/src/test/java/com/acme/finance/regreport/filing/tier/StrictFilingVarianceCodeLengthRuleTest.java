package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictFilingVarianceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictFilingVarianceCodeLengthRule rule = new StrictFilingVarianceCodeLengthRule(120);
        StrictFilingVariance item = StrictFilingVariances.newStrictFilingVariance("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
