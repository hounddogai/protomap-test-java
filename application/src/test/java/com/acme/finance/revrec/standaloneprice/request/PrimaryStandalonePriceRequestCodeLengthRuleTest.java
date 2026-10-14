package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryStandalonePriceRequestCodeLengthRule rule = new PrimaryStandalonePriceRequestCodeLengthRule(16);
        PrimaryStandalonePriceRequest item = PrimaryStandalonePriceRequests.newPrimaryStandalonePriceRequest("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
