package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CollateralNoticeRequiredCodeRule rule = new CollateralNoticeRequiredCodeRule("collateral notice needs a value");
        CollateralNotice item = CollateralNotices.newCollateralNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
