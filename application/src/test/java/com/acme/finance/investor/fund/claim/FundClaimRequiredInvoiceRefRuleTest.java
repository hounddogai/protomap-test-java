package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundClaimRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        FundClaimRequiredInvoiceRefRule rule = new FundClaimRequiredInvoiceRefRule("fund claim needs a value");
        FundClaim item = FundClaims.newFundClaim("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
