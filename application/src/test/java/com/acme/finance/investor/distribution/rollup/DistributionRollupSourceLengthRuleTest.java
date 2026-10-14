package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionRollupSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        DistributionRollupSourceLengthRule rule = new DistributionRollupSourceLengthRule(255);
        DistributionRollup item = DistributionRollups.newDistributionRollup("x", "y");
        item.setSource("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
