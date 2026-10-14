package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedNavProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedNavProfileCodeLengthRule rule = new CappedNavProfileCodeLengthRule(64);
        CappedNavProfile item = CappedNavProfiles.newCappedNavProfile("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
