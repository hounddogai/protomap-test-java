package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseClaimRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RightOfUseClaimRequiredTitleRule rule = new RightOfUseClaimRequiredTitleRule("right of use claim needs this field");
        RightOfUseClaim item = RightOfUseClaims.newRightOfUseClaim("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
