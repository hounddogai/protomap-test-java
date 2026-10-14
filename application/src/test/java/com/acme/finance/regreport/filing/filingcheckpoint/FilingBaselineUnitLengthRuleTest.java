package com.acme.finance.regreport.filing.filingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBaselineUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        FilingBaselineUnitLengthRule rule = new FilingBaselineUnitLengthRule(255);
        FilingBaseline item = FilingBaselines.newFilingBaseline("x", "y");
        item.setUnit("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
