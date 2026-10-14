package com.acme.finance.cashmgmt.bankstatement.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientBankStatementProfileCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        LenientBankStatementProfileCostRangeRule rule = new LenientBankStatementProfileCostRangeRule(8.2, 4157.4);
        LenientBankStatementProfile item = LenientBankStatementProfiles.newLenientBankStatementProfile("x", "y");
        item.setCost(4158.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
