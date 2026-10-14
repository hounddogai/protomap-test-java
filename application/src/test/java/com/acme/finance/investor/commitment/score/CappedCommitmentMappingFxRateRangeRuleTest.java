package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedCommitmentMappingFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        CappedCommitmentMappingFxRateRangeRule rule = new CappedCommitmentMappingFxRateRangeRule(5.1, 1477.2);
        CappedCommitmentMapping item = CappedCommitmentMappings.newCappedCommitmentMapping("x", "y");
        item.setFxRate(1478.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
