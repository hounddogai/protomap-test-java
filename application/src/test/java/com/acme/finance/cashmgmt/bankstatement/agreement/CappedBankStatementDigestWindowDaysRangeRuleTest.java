package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedBankStatementDigestWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        CappedBankStatementDigestWindowDaysRangeRule rule = new CappedBankStatementDigestWindowDaysRangeRule(32, 1000);
        CappedBankStatementDigest item = CappedBankStatementDigests.newCappedBankStatementDigest("x", "y");
        item.setWindowDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
