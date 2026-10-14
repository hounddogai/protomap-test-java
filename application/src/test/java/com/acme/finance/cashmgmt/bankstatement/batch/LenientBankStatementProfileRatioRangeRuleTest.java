package com.acme.finance.cashmgmt.bankstatement.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientBankStatementProfileRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        LenientBankStatementProfileRatioRangeRule rule = new LenientBankStatementProfileRatioRangeRule(3.1, 2416.3);
        LenientBankStatementProfile item = LenientBankStatementProfiles.newLenientBankStatementProfile("x", "y");
        item.setRatio(2417.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
