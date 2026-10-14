package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedCommitmentMappingFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        CappedCommitmentMappingFloorValueRangeRule rule = new CappedCommitmentMappingFloorValueRangeRule(1.0, 3039.6);
        CappedCommitmentMapping item = CappedCommitmentMappings.newCappedCommitmentMapping("x", "y");
        item.setFloorValue(3041.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
