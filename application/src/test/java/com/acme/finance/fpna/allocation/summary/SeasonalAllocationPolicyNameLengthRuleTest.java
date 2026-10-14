package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalAllocationPolicyNameLengthRuleTest {
    @Test
    void flagsALongName() {
        SeasonalAllocationPolicyNameLengthRule rule = new SeasonalAllocationPolicyNameLengthRule(64);
        SeasonalAllocationPolicy item = SeasonalAllocationPolicies.newSeasonalAllocationPolicy("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
