package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachClaimChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        CappedPolicyBreachClaimChecksumLengthRule rule = new CappedPolicyBreachClaimChecksumLengthRule(3600);
        CappedPolicyBreachClaim item = CappedPolicyBreachClaims.newCappedPolicyBreachClaim("x", "y");
        item.setChecksum("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
