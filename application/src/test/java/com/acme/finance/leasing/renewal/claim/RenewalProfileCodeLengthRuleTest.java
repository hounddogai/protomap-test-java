package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RenewalProfileCodeLengthRule rule = new RenewalProfileCodeLengthRule(80);
        RenewalProfile item = RenewalProfiles.newRenewalProfile("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
