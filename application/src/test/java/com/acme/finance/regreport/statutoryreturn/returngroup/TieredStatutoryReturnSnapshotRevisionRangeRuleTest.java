package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredStatutoryReturnSnapshotRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        TieredStatutoryReturnSnapshotRevisionRangeRule rule = new TieredStatutoryReturnSnapshotRevisionRangeRule(32, 86400);
        TieredStatutoryReturnSnapshot item = TieredStatutoryReturnSnapshots.newTieredStatutoryReturnSnapshot("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
