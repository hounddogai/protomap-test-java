package com.acme.finance.regreport.statutoryreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnSnapshotRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StatutoryReturnSnapshotRequiredLabelRule rule = new StatutoryReturnSnapshotRequiredLabelRule("statutory return snapshot needs this field");
        StatutoryReturnSnapshot item = StatutoryReturnSnapshots.newStatutoryReturnSnapshot("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
