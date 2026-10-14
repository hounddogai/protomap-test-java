package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RightOfUseClaimRequiredCodeRule rule = new RightOfUseClaimRequiredCodeRule("right of use claim needs an entry");
        RightOfUseClaim item = RightOfUseClaims.newRightOfUseClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
