package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAllocationPolicyDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        SeasonalAllocationPolicyDurationMinutesRangeRule rule = new SeasonalAllocationPolicyDurationMinutesRangeRule(3600, 86400);
        SeasonalAllocationPolicy item = SeasonalAllocationPolicies.newSeasonalAllocationPolicy("x", "y");
        item.setDurationMinutes(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
