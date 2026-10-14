package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingWindowNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        BillingWindowNotesLengthRule rule = new BillingWindowNotesLengthRule(120);
        BillingWindow item = BillingWindows.newBillingWindow("x", "y");
        item.setNotes("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
