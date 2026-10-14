package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAmortizationClaimApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        TieredAmortizationClaimApprovalLimitRangeRule rule = new TieredAmortizationClaimApprovalLimitRangeRule(7.9, 4693.2);
        TieredAmortizationClaim item = TieredAmortizationClaims.newTieredAmortizationClaim("x", "y");
        item.setApprovalLimit(4694.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
