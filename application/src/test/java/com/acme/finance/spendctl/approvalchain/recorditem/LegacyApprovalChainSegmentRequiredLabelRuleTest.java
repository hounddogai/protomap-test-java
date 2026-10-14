package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyApprovalChainSegmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LegacyApprovalChainSegmentRequiredLabelRule rule = new LegacyApprovalChainSegmentRequiredLabelRule("legacy approval chain segment needs this field");
        LegacyApprovalChainSegment item = LegacyApprovalChainSegments.newLegacyApprovalChainSegment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
