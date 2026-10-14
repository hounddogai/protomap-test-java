package com.acme.finance.revrec.contract.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractReservationRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        ContractReservationRegionLengthRule rule = new ContractReservationRegionLengthRule(32);
        ContractReservation item = ContractReservations.newContractReservation("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
