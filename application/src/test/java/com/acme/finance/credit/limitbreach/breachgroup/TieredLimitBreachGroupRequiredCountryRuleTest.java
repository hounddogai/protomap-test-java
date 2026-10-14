package com.acme.finance.credit.limitbreach.breachgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredLimitBreachGroupRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        TieredLimitBreachGroupRequiredCountryRule rule = new TieredLimitBreachGroupRequiredCountryRule("tiered limit breach group needs a value");
        TieredLimitBreachGroup item = TieredLimitBreachGroups.newTieredLimitBreachGroup("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
