package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAllocationRollupApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        TieredAllocationRollupApprovalLimitRangeRule rule = new TieredAllocationRollupApprovalLimitRangeRule(6.6, 4450.6);
        TieredAllocationRollup item = TieredAllocationRollups.newTieredAllocationRollup("x", "y");
        item.setApprovalLimit(4452.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
