package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralEntryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CollateralEntryRequiredNameRule rule = new CollateralEntryRequiredNameRule("collateral entry needs a value");
        CollateralEntry item = CollateralEntries.newCollateralEntry("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
