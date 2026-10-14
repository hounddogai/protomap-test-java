package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedNavGroupNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedNavGroupNameLengthRule rule = new CappedNavGroupNameLengthRule(120);
        CappedNavGroup item = CappedNavGroups.newCappedNavGroup("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
