package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralNoticeRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CollateralNoticeRequiredLabelRule rule = new CollateralNoticeRequiredLabelRule("collateral notice needs an entry");
        CollateralNotice item = CollateralNotices.newCollateralNotice("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
