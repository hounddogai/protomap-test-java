package com.acme.finance.regreport.filing.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingProfileCodeLengthRule rule = new FilingProfileCodeLengthRule(255);
        FilingProfile item = FilingProfiles.newFilingProfile("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
