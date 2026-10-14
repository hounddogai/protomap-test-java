package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralEntryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CollateralEntryRequiredCodeRule rule = new CollateralEntryRequiredCodeRule("collateral entry needs a value");
        CollateralEntry item = CollateralEntries.newCollateralEntry("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
