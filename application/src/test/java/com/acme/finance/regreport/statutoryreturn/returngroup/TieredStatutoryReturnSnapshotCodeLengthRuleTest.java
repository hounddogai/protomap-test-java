package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredStatutoryReturnSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredStatutoryReturnSnapshotCodeLengthRule rule = new TieredStatutoryReturnSnapshotCodeLengthRule(120);
        TieredStatutoryReturnSnapshot item = TieredStatutoryReturnSnapshots.newTieredStatutoryReturnSnapshot("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
