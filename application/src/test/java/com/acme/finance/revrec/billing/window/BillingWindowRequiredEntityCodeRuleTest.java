package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingWindowRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        BillingWindowRequiredEntityCodeRule rule = new BillingWindowRequiredEntityCodeRule("billing window needs an entry");
        BillingWindow item = BillingWindows.newBillingWindow("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
