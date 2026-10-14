package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnDraftRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        StrictStatutoryReturnDraftRequiredCountryRule rule = new StrictStatutoryReturnDraftRequiredCountryRule("strict statutory return draft needs an entry");
        StrictStatutoryReturnDraft item = StrictStatutoryReturnDrafts.newStrictStatutoryReturnDraft("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
