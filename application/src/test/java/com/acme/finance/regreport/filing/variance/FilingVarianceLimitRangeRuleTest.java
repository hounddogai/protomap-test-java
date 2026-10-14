package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingVarianceLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        FilingVarianceLimitRangeRule rule = new FilingVarianceLimitRangeRule(64, 3600);
        FilingVariance item = FilingVariances.newFilingVariance("x", "y");
        item.setLimit(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
