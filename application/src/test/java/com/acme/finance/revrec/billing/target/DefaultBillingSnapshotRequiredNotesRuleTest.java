package com.acme.finance.revrec.billing.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultBillingSnapshotRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        DefaultBillingSnapshotRequiredNotesRule rule = new DefaultBillingSnapshotRequiredNotesRule("default billing snapshot needs this field");
        DefaultBillingSnapshot item = DefaultBillingSnapshots.newDefaultBillingSnapshot("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
