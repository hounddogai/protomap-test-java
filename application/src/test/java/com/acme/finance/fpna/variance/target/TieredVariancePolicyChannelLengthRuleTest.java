package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredVariancePolicyChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        TieredVariancePolicyChannelLengthRule rule = new TieredVariancePolicyChannelLengthRule(32);
        TieredVariancePolicy item = TieredVariancePolicies.newTieredVariancePolicy("x", "y");
        item.setChannel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
