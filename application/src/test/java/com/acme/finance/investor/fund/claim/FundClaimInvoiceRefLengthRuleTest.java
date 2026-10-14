package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundClaimInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        FundClaimInvoiceRefLengthRule rule = new FundClaimInvoiceRefLengthRule(1000);
        FundClaim item = FundClaims.newFundClaim("x", "y");
        item.setInvoiceRef("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
