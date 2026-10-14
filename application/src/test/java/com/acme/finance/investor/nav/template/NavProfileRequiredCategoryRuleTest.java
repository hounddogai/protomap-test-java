package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavProfileRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        NavProfileRequiredCategoryRule rule = new NavProfileRequiredCategoryRule("nav profile needs this field");
        NavProfile item = NavProfiles.newNavProfile("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
