package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingProfileCodeLengthRule rule = new FilingProfileCodeLengthRule(3600);
        FilingProfile item = FilingProfiles.newFilingProfile("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
