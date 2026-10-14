package com.acme.finance.revrec.contract.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractReservationRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        ContractReservationRevisionRangeRule rule = new ContractReservationRevisionRangeRule(64, 120);
        ContractReservation item = ContractReservations.newContractReservation("x", "y");
        item.setRevision(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
