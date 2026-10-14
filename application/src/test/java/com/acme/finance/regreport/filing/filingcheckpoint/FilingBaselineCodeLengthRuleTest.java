package com.acme.finance.regreport.filing.filingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingBaselineCodeLengthRule rule = new FilingBaselineCodeLengthRule(120);
        FilingBaseline item = FilingBaselines.newFilingBaseline("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
