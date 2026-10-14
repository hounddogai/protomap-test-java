package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceGroupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        VarianceGroupTitleLengthRule rule = new VarianceGroupTitleLengthRule(80);
        VarianceGroup item = VarianceGroups.newVarianceGroup("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
