package com.acme.finance.fpna.driver.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDriverSnapshotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AdaptiveDriverSnapshotRequiredTitleRule rule = new AdaptiveDriverSnapshotRequiredTitleRule("adaptive driver snapshot needs an entry");
        AdaptiveDriverSnapshot item = AdaptiveDriverSnapshots.newAdaptiveDriverSnapshot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
