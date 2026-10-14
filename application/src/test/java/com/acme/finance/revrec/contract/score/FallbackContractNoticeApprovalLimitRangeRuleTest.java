package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackContractNoticeApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        FallbackContractNoticeApprovalLimitRangeRule rule = new FallbackContractNoticeApprovalLimitRangeRule(9.9, 1343.6);
        FallbackContractNotice item = FallbackContractNotices.newFallbackContractNotice("x", "y");
        item.setApprovalLimit(1345.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
