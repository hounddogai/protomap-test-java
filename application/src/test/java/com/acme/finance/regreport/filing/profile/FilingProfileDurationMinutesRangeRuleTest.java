package com.acme.finance.regreport.filing.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingProfileDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        FilingProfileDurationMinutesRangeRule rule = new FilingProfileDurationMinutesRangeRule(255, 1000);
        FilingProfile item = FilingProfiles.newFilingProfile("x", "y");
        item.setDurationMinutes(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
