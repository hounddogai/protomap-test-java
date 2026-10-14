package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralRequestCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        CollateralRequestCounterpartyLengthRule rule = new CollateralRequestCounterpartyLengthRule(255);
        CollateralRequest item = CollateralRequests.newCollateralRequest("x", "y");
        item.setCounterparty("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
