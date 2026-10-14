package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingRollupCodeLengthRule rule = new FilingRollupCodeLengthRule(86400);
        FilingRollup item = FilingRollups.newFilingRollup("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
