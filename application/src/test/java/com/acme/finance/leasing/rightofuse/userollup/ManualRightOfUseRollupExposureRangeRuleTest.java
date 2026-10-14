package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRightOfUseRollupExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ManualRightOfUseRollupExposureRangeRule rule = new ManualRightOfUseRollupExposureRangeRule(8.7, 1627.0);
        ManualRightOfUseRollup item = ManualRightOfUseRollups.newManualRightOfUseRollup("x", "y");
        item.setExposure(1628.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
