package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedNavProfileNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedNavProfileNameLengthRule rule = new CappedNavProfileNameLengthRule(64);
        CappedNavProfile item = CappedNavProfiles.newCappedNavProfile("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
