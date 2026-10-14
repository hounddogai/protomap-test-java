package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseClaimGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        RightOfUseClaimGlAccountLengthRule rule = new RightOfUseClaimGlAccountLengthRule(80);
        RightOfUseClaim item = RightOfUseClaims.newRightOfUseClaim("x", "y");
        item.setGlAccount("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
