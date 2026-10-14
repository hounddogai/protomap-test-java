package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalAllocationPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalAllocationPolicyRequiredCodeRule rule = new SeasonalAllocationPolicyRequiredCodeRule("seasonal allocation policy needs a value");
        SeasonalAllocationPolicy item = SeasonalAllocationPolicies.newSeasonalAllocationPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
