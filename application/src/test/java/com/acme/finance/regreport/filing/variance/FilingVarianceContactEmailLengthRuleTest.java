package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingVarianceContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        FilingVarianceContactEmailLengthRule rule = new FilingVarianceContactEmailLengthRule(80);
        FilingVariance item = FilingVariances.newFilingVariance("x", "y");
        item.setContactEmail("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
