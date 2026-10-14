package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingEstimateFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        FilingEstimateFiscalPeriodLengthRule rule = new FilingEstimateFiscalPeriodLengthRule(32);
        FilingEstimate item = FilingEstimates.newFilingEstimate("x", "y");
        item.setFiscalPeriod("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
