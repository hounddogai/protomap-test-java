package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryContractRequestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimaryContractRequestNameLengthRule rule = new PrimaryContractRequestNameLengthRule(32);
        PrimaryContractRequest item = PrimaryContractRequests.newPrimaryContractRequest("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
