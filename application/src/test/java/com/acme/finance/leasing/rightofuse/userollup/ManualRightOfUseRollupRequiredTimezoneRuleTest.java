package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRightOfUseRollupRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        ManualRightOfUseRollupRequiredTimezoneRule rule = new ManualRightOfUseRollupRequiredTimezoneRule("manual right of use rollup needs a value");
        ManualRightOfUseRollup item = ManualRightOfUseRollups.newManualRightOfUseRollup("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
