package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnGroupRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        SeasonalStatutoryReturnGroupRequiredLocaleRule rule = new SeasonalStatutoryReturnGroupRequiredLocaleRule("seasonal statutory return group needs an entry");
        SeasonalStatutoryReturnGroup item = SeasonalStatutoryReturnGroups.newSeasonalStatutoryReturnGroup("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
