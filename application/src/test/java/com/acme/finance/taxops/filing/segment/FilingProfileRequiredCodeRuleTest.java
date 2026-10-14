package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingProfileRequiredCodeRule rule = new FilingProfileRequiredCodeRule("filing profile needs an entry");
        FilingProfile item = FilingProfiles.newFilingProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
