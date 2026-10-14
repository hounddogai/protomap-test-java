package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyVarianceTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyVarianceTargetCodeLengthRule rule = new LegacyVarianceTargetCodeLengthRule(86400);
        LegacyVarianceTarget item = LegacyVarianceTargets.newLegacyVarianceTarget("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
