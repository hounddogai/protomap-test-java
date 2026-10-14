package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedFilingBaselineNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedFilingBaselineNameLengthRule rule = new CappedFilingBaselineNameLengthRule(3600);
        CappedFilingBaseline item = CappedFilingBaselines.newCappedFilingBaseline("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
