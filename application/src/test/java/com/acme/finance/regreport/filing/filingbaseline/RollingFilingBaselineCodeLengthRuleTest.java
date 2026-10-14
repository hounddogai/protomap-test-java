package com.acme.finance.regreport.filing.filingbaseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFilingBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingFilingBaselineCodeLengthRule rule = new RollingFilingBaselineCodeLengthRule(1000);
        RollingFilingBaseline item = RollingFilingBaselines.newRollingFilingBaseline("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
