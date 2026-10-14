package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalFilingBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalFilingBaselineCodeLengthRule rule = new RegionalFilingBaselineCodeLengthRule(3600);
        RegionalFilingBaseline item = RegionalFilingBaselines.newRegionalFilingBaseline("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
