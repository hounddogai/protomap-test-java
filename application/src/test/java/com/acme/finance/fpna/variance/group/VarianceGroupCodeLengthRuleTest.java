package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VarianceGroupCodeLengthRule rule = new VarianceGroupCodeLengthRule(64);
        VarianceGroup item = VarianceGroups.newVarianceGroup("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
