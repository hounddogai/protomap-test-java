package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredFilingAgreementValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        TieredFilingAgreementValueDateRangeRule rule = new TieredFilingAgreementValueDateRangeRule(32, 80);
        TieredFilingAgreement item = TieredFilingAgreements.newTieredFilingAgreement("x", "y");
        item.setValueDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
