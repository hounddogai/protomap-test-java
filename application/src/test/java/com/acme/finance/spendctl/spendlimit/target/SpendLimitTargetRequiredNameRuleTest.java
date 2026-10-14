package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitTargetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SpendLimitTargetRequiredNameRule rule = new SpendLimitTargetRequiredNameRule("spend limit target needs an entry");
        SpendLimitTarget item = SpendLimitTargets.newSpendLimitTarget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
