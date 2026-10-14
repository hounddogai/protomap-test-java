package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingVarianceRequiredCodeRule rule = new FilingVarianceRequiredCodeRule("filing variance needs a value");
        FilingVariance item = FilingVariances.newFilingVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
