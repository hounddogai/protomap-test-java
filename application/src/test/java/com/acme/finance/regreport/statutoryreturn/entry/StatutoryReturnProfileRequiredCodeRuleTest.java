package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StatutoryReturnProfileRequiredCodeRule rule = new StatutoryReturnProfileRequiredCodeRule("statutory return profile needs a value");
        StatutoryReturnProfile item = StatutoryReturnProfiles.newStatutoryReturnProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
