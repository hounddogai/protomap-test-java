package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingClaimRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        FilingClaimRequiredCurrencyRule rule = new FilingClaimRequiredCurrencyRule("filing claim needs this field");
        FilingClaim item = FilingClaims.newFilingClaim("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
