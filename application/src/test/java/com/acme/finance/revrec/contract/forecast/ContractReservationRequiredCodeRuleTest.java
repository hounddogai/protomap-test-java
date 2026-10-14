package com.acme.finance.revrec.contract.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ContractReservationRequiredCodeRule rule = new ContractReservationRequiredCodeRule("contract reservation needs an entry");
        ContractReservation item = ContractReservations.newContractReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
