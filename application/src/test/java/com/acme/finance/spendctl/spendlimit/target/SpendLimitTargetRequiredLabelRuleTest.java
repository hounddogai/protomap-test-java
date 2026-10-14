package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitTargetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SpendLimitTargetRequiredLabelRule rule = new SpendLimitTargetRequiredLabelRule("spend limit target needs this field");
        SpendLimitTarget item = SpendLimitTargets.newSpendLimitTarget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
