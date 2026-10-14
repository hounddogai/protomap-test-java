package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavProfileRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        NavProfileRequiredCountryRule rule = new NavProfileRequiredCountryRule("nav profile needs this field");
        NavProfile item = NavProfiles.newNavProfile("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
