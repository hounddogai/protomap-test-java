package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseEntryScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        RightOfUseEntryScoreRangeRule rule = new RightOfUseEntryScoreRangeRule(9.7, 3425.9);
        RightOfUseEntry item = RightOfUseEntries.newRightOfUseEntry("x", "y");
        item.setScore(3427.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
