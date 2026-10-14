package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedCommitmentMappingInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        CappedCommitmentMappingInterestRateRangeRule rule = new CappedCommitmentMappingInterestRateRangeRule(8.4, 2113.9);
        CappedCommitmentMapping item = CappedCommitmentMappings.newCappedCommitmentMapping("x", "y");
        item.setInterestRate(2115.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
