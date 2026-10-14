package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredStatutoryReturnSnapshotSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        TieredStatutoryReturnSnapshotSequenceRangeRule rule = new TieredStatutoryReturnSnapshotSequenceRangeRule(80, 120);
        TieredStatutoryReturnSnapshot item = TieredStatutoryReturnSnapshots.newTieredStatutoryReturnSnapshot("x", "y");
        item.setSequence(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
