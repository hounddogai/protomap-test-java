package com.acme.finance.credit.collateral.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralClaimRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        CollateralClaimRequiredCostCenterRule rule = new CollateralClaimRequiredCostCenterRule("collateral claim needs this field");
        CollateralClaim item = CollateralClaims.newCollateralClaim("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
