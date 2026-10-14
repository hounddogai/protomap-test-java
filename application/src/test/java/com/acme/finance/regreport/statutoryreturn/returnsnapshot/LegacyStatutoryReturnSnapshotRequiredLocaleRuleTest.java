package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnSnapshotRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        LegacyStatutoryReturnSnapshotRequiredLocaleRule rule = new LegacyStatutoryReturnSnapshotRequiredLocaleRule("legacy statutory return snapshot needs a value");
        LegacyStatutoryReturnSnapshot item = LegacyStatutoryReturnSnapshots.newLegacyStatutoryReturnSnapshot("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
