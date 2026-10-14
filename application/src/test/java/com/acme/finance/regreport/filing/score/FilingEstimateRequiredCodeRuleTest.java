package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingEstimateRequiredCodeRule rule = new FilingEstimateRequiredCodeRule("filing estimate needs a value");
        FilingEstimate item = FilingEstimates.newFilingEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
