package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveBankStatementRecordMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        AdaptiveBankStatementRecordMinimumRangeRule rule = new AdaptiveBankStatementRecordMinimumRangeRule(4.7, 1981.2);
        AdaptiveBankStatementRecord item = AdaptiveBankStatementRecords.newAdaptiveBankStatementRecord("x", "y");
        item.setMinimum(1982.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
