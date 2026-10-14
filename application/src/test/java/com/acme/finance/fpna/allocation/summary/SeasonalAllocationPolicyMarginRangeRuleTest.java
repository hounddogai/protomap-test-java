package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAllocationPolicyMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        SeasonalAllocationPolicyMarginRangeRule rule = new SeasonalAllocationPolicyMarginRangeRule(3.4, 4251.7);
        SeasonalAllocationPolicy item = SeasonalAllocationPolicies.newSeasonalAllocationPolicy("x", "y");
        item.setMargin(4253.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
