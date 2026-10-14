package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRightOfUseRollupRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ManualRightOfUseRollupRequiredNameRule rule = new ManualRightOfUseRollupRequiredNameRule("manual right of use rollup needs a value");
        ManualRightOfUseRollup item = ManualRightOfUseRollups.newManualRightOfUseRollup("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
