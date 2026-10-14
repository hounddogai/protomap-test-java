package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyApprovalChainSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyApprovalChainSegmentRequiredCodeRule rule = new LegacyApprovalChainSegmentRequiredCodeRule("legacy approval chain segment needs an entry");
        LegacyApprovalChainSegment item = LegacyApprovalChainSegments.newLegacyApprovalChainSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
