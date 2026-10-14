package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachClaimRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        CappedPolicyBreachClaimRequiredChecksumRule rule = new CappedPolicyBreachClaimRequiredChecksumRule("capped policy breach claim needs an entry");
        CappedPolicyBreachClaim item = CappedPolicyBreachClaims.newCappedPolicyBreachClaim("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
