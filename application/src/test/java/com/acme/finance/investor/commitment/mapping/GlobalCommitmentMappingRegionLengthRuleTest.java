package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentMappingRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        GlobalCommitmentMappingRegionLengthRule rule = new GlobalCommitmentMappingRegionLengthRule(3600);
        GlobalCommitmentMapping item = GlobalCommitmentMappings.newGlobalCommitmentMapping("x", "y");
        item.setRegion("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
