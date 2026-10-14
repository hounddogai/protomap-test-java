package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavOverrideRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        NavOverrideRequiredLedgerCodeRule rule = new NavOverrideRequiredLedgerCodeRule("nav override needs an entry");
        NavOverride item = NavOverrides.newNavOverride("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
