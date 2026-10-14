package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnProfileRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        StatutoryReturnProfileRequiredLocaleRule rule = new StatutoryReturnProfileRequiredLocaleRule("statutory return profile needs an entry");
        StatutoryReturnProfile item = StatutoryReturnProfiles.newStatutoryReturnProfile("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
