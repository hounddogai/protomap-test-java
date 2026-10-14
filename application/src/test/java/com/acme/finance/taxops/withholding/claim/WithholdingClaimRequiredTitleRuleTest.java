package com.acme.finance.taxops.withholding.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingClaimRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WithholdingClaimRequiredTitleRule rule = new WithholdingClaimRequiredTitleRule("withholding claim needs a value");
        WithholdingClaim item = WithholdingClaims.newWithholdingClaim("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
