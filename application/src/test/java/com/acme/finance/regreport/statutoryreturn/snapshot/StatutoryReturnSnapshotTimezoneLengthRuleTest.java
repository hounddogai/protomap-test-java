package com.acme.finance.regreport.statutoryreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnSnapshotTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        StatutoryReturnSnapshotTimezoneLengthRule rule = new StatutoryReturnSnapshotTimezoneLengthRule(3600);
        StatutoryReturnSnapshot item = StatutoryReturnSnapshots.newStatutoryReturnSnapshot("x", "y");
        item.setTimezone("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
