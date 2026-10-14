package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRightOfUseRollupTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        ManualRightOfUseRollupTimezoneLengthRule rule = new ManualRightOfUseRollupTimezoneLengthRule(16);
        ManualRightOfUseRollup item = ManualRightOfUseRollups.newManualRightOfUseRollup("x", "y");
        item.setTimezone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
