package com.acme.finance.spendctl.spendlimit.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredSpendLimitRuleDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        TieredSpendLimitRuleDescriptionLengthRule rule = new TieredSpendLimitRuleDescriptionLengthRule(64);
        TieredSpendLimitRule item = TieredSpendLimitRules.newTieredSpendLimitRule("x", "y");
        item.setDescription("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
