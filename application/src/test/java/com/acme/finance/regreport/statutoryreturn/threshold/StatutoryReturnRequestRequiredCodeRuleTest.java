package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StatutoryReturnRequestRequiredCodeRule rule = new StatutoryReturnRequestRequiredCodeRule("statutory return request needs an entry");
        StatutoryReturnRequest item = StatutoryReturnRequests.newStatutoryReturnRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
