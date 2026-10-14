package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedNavGroupRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CappedNavGroupRequiredNameRule rule = new CappedNavGroupRequiredNameRule("capped nav group needs a value");
        CappedNavGroup item = CappedNavGroups.newCappedNavGroup("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
