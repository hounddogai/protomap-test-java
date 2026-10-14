package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralDigestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CollateralDigestRequiredTitleRule rule = new CollateralDigestRequiredTitleRule("collateral digest needs this field");
        CollateralDigest item = CollateralDigests.newCollateralDigest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
