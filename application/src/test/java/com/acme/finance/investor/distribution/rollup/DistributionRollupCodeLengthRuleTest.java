package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DistributionRollupCodeLengthRule rule = new DistributionRollupCodeLengthRule(64);
        DistributionRollup item = DistributionRollups.newDistributionRollup("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
