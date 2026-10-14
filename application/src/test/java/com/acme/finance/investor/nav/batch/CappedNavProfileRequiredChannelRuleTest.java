package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedNavProfileRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        CappedNavProfileRequiredChannelRule rule = new CappedNavProfileRequiredChannelRule("capped nav profile needs a value");
        CappedNavProfile item = CappedNavProfiles.newCappedNavProfile("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
