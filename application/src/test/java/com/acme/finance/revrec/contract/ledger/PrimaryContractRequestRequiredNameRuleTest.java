package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryContractRequestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PrimaryContractRequestRequiredNameRule rule = new PrimaryContractRequestRequiredNameRule("primary contract request needs an entry");
        PrimaryContractRequest item = PrimaryContractRequests.newPrimaryContractRequest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
