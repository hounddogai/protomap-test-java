package com.acme.finance.regreport.filing.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingProfileUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        FilingProfileUnitLengthRule rule = new FilingProfileUnitLengthRule(64);
        FilingProfile item = FilingProfiles.newFilingProfile("x", "y");
        item.setUnit("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
