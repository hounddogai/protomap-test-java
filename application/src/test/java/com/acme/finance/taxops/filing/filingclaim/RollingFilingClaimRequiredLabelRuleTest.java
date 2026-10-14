package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFilingClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RollingFilingClaimRequiredLabelRule rule = new RollingFilingClaimRequiredLabelRule("rolling filing claim needs a value");
        RollingFilingClaim item = RollingFilingClaims.newRollingFilingClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
