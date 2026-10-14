package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredStatutoryReturnSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredStatutoryReturnSnapshotRequiredCodeRule rule = new TieredStatutoryReturnSnapshotRequiredCodeRule("tiered statutory return snapshot needs a value");
        TieredStatutoryReturnSnapshot item = TieredStatutoryReturnSnapshots.newTieredStatutoryReturnSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
