package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingVarianceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingVarianceCodeLengthRule rule = new FilingVarianceCodeLengthRule(16);
        FilingVariance item = FilingVariances.newFilingVariance("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
