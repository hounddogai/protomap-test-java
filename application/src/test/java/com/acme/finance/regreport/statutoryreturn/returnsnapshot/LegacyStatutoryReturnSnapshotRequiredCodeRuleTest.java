package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyStatutoryReturnSnapshotRequiredCodeRule rule = new LegacyStatutoryReturnSnapshotRequiredCodeRule("legacy statutory return snapshot needs an entry");
        LegacyStatutoryReturnSnapshot item = LegacyStatutoryReturnSnapshots.newLegacyStatutoryReturnSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
