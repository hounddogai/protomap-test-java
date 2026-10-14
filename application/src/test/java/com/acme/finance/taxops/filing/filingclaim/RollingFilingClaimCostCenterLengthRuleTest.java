package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFilingClaimCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        RollingFilingClaimCostCenterLengthRule rule = new RollingFilingClaimCostCenterLengthRule(1000);
        RollingFilingClaim item = RollingFilingClaims.newRollingFilingClaim("x", "y");
        item.setCostCenter("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
