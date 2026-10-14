package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyApprovalChainSegmentLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        LegacyApprovalChainSegmentLimitRangeRule rule = new LegacyApprovalChainSegmentLimitRangeRule(80, 80);
        LegacyApprovalChainSegment item = LegacyApprovalChainSegments.newLegacyApprovalChainSegment("x", "y");
        item.setLimit(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
