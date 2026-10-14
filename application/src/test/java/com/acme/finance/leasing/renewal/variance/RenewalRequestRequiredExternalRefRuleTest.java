package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalRequestRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        RenewalRequestRequiredExternalRefRule rule = new RenewalRequestRequiredExternalRefRule("renewal request needs an entry");
        RenewalRequest item = RenewalRequests.newRenewalRequest("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
