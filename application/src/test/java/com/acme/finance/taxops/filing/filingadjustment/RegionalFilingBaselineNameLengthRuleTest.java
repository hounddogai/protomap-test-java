package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalFilingBaselineNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RegionalFilingBaselineNameLengthRule rule = new RegionalFilingBaselineNameLengthRule(1000);
        RegionalFilingBaseline item = RegionalFilingBaselines.newRegionalFilingBaseline("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
