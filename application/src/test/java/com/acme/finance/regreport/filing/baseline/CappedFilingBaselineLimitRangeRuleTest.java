package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedFilingBaselineLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        CappedFilingBaselineLimitRangeRule rule = new CappedFilingBaselineLimitRangeRule(120, 1000);
        CappedFilingBaseline item = CappedFilingBaselines.newCappedFilingBaseline("x", "y");
        item.setLimit(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
