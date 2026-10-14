package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFilingClaimRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        RollingFilingClaimRequiredCostCenterRule rule = new RollingFilingClaimRequiredCostCenterRule("rolling filing claim needs an entry");
        RollingFilingClaim item = RollingFilingClaims.newRollingFilingClaim("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
