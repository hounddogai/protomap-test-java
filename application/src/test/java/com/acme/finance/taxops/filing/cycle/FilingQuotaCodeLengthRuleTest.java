package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingQuotaCodeLengthRule rule = new FilingQuotaCodeLengthRule(64);
        FilingQuota item = FilingQuotas.newFilingQuota("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
