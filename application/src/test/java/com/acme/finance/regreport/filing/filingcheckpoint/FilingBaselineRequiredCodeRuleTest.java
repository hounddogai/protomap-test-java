package com.acme.finance.regreport.filing.filingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingBaselineRequiredCodeRule rule = new FilingBaselineRequiredCodeRule("filing baseline needs this field");
        FilingBaseline item = FilingBaselines.newFilingBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
