package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredFundDigestApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        TieredFundDigestApprovalLimitRangeRule rule = new TieredFundDigestApprovalLimitRangeRule(3.1, 4390.2);
        TieredFundDigest item = TieredFundDigests.newTieredFundDigest("x", "y");
        item.setApprovalLimit(4391.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
