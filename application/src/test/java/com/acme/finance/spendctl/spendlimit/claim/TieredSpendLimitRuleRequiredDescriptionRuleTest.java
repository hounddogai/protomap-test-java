package com.acme.finance.spendctl.spendlimit.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredSpendLimitRuleRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        TieredSpendLimitRuleRequiredDescriptionRule rule = new TieredSpendLimitRuleRequiredDescriptionRule("tiered spend limit rule needs this field");
        TieredSpendLimitRule item = TieredSpendLimitRules.newTieredSpendLimitRule("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
