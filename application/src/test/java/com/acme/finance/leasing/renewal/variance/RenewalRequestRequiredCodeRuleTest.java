package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RenewalRequestRequiredCodeRule rule = new RenewalRequestRequiredCodeRule("renewal request needs a value");
        RenewalRequest item = RenewalRequests.newRenewalRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
