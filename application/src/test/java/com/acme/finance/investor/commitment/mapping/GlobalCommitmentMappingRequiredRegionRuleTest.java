package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentMappingRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        GlobalCommitmentMappingRequiredRegionRule rule = new GlobalCommitmentMappingRequiredRegionRule("global commitment mapping needs a value");
        GlobalCommitmentMapping item = GlobalCommitmentMappings.newGlobalCommitmentMapping("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
