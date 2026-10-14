package com.acme.finance.revrec.deferral.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralRequestRequiredCodeRule rule = new DeferralRequestRequiredCodeRule("deferral request needs an entry");
        DeferralRequest item = DeferralRequests.newDeferralRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
