package com.acme.finance.fpna.variance.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VarianceProfileCodeLengthRule rule = new VarianceProfileCodeLengthRule(16);
        VarianceProfile item = VarianceProfiles.newVarianceProfile("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
