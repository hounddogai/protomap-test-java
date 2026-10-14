package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingQuotaRequiredCodeRule rule = new FilingQuotaRequiredCodeRule("filing quota needs a value");
        FilingQuota item = FilingQuotas.newFilingQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
