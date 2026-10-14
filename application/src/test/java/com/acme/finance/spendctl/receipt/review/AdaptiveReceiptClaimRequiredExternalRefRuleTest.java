package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveReceiptClaimRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        AdaptiveReceiptClaimRequiredExternalRefRule rule = new AdaptiveReceiptClaimRequiredExternalRefRule("adaptive receipt claim needs a value");
        AdaptiveReceiptClaim item = AdaptiveReceiptClaims.newAdaptiveReceiptClaim("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
