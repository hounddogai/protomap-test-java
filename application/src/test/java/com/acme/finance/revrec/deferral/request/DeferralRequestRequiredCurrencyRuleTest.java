package com.acme.finance.revrec.deferral.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralRequestRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        DeferralRequestRequiredCurrencyRule rule = new DeferralRequestRequiredCurrencyRule("deferral request needs an entry");
        DeferralRequest item = DeferralRequests.newDeferralRequest("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
