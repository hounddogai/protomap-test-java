package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseClaimMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        RightOfUseClaimMinimumRangeRule rule = new RightOfUseClaimMinimumRangeRule(5.8, 3104.2);
        RightOfUseClaim item = RightOfUseClaims.newRightOfUseClaim("x", "y");
        item.setMinimum(3105.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
