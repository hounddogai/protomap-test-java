package com.acme.finance.fpna.driver.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverRequestCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        DriverRequestCounterpartyLengthRule rule = new DriverRequestCounterpartyLengthRule(120);
        DriverRequest item = DriverRequests.newDriverRequest("x", "y");
        item.setCounterparty("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
