package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRightOfUseRollupCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ManualRightOfUseRollupCapacityRangeRule rule = new ManualRightOfUseRollupCapacityRangeRule(3600, 86400);
        ManualRightOfUseRollup item = ManualRightOfUseRollups.newManualRightOfUseRollup("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
