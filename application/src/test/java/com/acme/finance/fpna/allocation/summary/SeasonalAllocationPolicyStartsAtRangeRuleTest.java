package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAllocationPolicyStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        SeasonalAllocationPolicyStartsAtRangeRule rule = new SeasonalAllocationPolicyStartsAtRangeRule(32, 86400);
        SeasonalAllocationPolicy item = SeasonalAllocationPolicies.newSeasonalAllocationPolicy("x", "y");
        item.setStartsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
