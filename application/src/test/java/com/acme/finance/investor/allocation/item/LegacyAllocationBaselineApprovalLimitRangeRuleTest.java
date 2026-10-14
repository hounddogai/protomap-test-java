package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAllocationBaselineApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        LegacyAllocationBaselineApprovalLimitRangeRule rule = new LegacyAllocationBaselineApprovalLimitRangeRule(5.9, 1026.2);
        LegacyAllocationBaseline item = LegacyAllocationBaselines.newLegacyAllocationBaseline("x", "y");
        item.setApprovalLimit(1027.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
