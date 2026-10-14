package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavProfileCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        NavProfileCategoryLengthRule rule = new NavProfileCategoryLengthRule(86400);
        NavProfile item = NavProfiles.newNavProfile("x", "y");
        item.setCategory("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
