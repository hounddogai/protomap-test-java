package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAmortizationClaimApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        ManualAmortizationClaimApprovalLimitRangeRule rule = new ManualAmortizationClaimApprovalLimitRangeRule(7.5, 4842.1);
        ManualAmortizationClaim item = ManualAmortizationClaims.newManualAmortizationClaim("x", "y");
        item.setApprovalLimit(4843.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
