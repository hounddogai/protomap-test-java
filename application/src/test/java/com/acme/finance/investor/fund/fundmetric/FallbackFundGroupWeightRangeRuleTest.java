package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackFundGroupWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        FallbackFundGroupWeightRangeRule rule = new FallbackFundGroupWeightRangeRule(9.5, 4241.4);
        FallbackFundGroup item = FallbackFundGroups.newFallbackFundGroup("x", "y");
        item.setWeight(4242.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
