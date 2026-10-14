package com.acme.finance.closeops.elimination.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationEntryWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        EliminationEntryWeightRangeRule rule = new EliminationEntryWeightRangeRule(6.5, 3114.9);
        EliminationEntry item = EliminationEntries.newEliminationEntry("x", "y");
        item.setWeight(3116.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
