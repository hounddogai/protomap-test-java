package com.acme.finance.regreport.statutoryreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnSnapshotLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StatutoryReturnSnapshotLabelLengthRule rule = new StatutoryReturnSnapshotLabelLengthRule(80);
        StatutoryReturnSnapshot item = StatutoryReturnSnapshots.newStatutoryReturnSnapshot("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
