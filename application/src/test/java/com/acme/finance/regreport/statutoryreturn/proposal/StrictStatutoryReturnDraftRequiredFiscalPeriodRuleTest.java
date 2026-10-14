package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnDraftRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        StrictStatutoryReturnDraftRequiredFiscalPeriodRule rule = new StrictStatutoryReturnDraftRequiredFiscalPeriodRule("strict statutory return draft needs a value");
        StrictStatutoryReturnDraft item = StrictStatutoryReturnDrafts.newStrictStatutoryReturnDraft("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
