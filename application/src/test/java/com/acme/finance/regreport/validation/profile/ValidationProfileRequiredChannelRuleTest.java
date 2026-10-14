package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationProfileRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        ValidationProfileRequiredChannelRule rule = new ValidationProfileRequiredChannelRule("validation profile needs this field");
        ValidationProfile item = ValidationProfiles.newValidationProfile("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
