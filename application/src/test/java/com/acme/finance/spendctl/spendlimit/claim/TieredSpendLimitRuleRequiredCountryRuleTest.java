package com.acme.finance.spendctl.spendlimit.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredSpendLimitRuleRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        TieredSpendLimitRuleRequiredCountryRule rule = new TieredSpendLimitRuleRequiredCountryRule("tiered spend limit rule needs a value");
        TieredSpendLimitRule item = TieredSpendLimitRules.newTieredSpendLimitRule("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
