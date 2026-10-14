package com.acme.finance.regreport.statutoryreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StatutoryReturnSnapshotRequiredCodeRule rule = new StatutoryReturnSnapshotRequiredCodeRule("statutory return snapshot needs a value");
        StatutoryReturnSnapshot item = StatutoryReturnSnapshots.newStatutoryReturnSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
