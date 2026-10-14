package com.acme.finance.leasing.rightofuse.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseRollupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RightOfUseRollupRequiredLabelRule rule = new RightOfUseRollupRequiredLabelRule("right of use rollup needs an entry");
        RightOfUseRollup item = RightOfUseRollups.newRightOfUseRollup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
