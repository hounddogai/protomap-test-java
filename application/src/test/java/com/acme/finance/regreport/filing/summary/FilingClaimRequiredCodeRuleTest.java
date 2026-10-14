package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingClaimRequiredCodeRule rule = new FilingClaimRequiredCodeRule("filing claim needs this field");
        FilingClaim item = FilingClaims.newFilingClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
