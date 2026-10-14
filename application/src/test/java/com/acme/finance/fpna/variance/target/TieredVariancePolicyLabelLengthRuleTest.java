package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredVariancePolicyLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TieredVariancePolicyLabelLengthRule rule = new TieredVariancePolicyLabelLengthRule(64);
        TieredVariancePolicy item = TieredVariancePolicies.newTieredVariancePolicy("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
