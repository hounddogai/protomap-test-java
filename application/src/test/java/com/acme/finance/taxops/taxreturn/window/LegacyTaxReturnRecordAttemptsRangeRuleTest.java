package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnRecordAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        LegacyTaxReturnRecordAttemptsRangeRule rule = new LegacyTaxReturnRecordAttemptsRangeRule(3600, 86400);
        LegacyTaxReturnRecord item = LegacyTaxReturnRecords.newLegacyTaxReturnRecord("x", "y");
        item.setAttempts(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
