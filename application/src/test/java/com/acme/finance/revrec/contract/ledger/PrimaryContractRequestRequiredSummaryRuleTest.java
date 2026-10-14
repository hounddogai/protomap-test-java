package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryContractRequestRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        PrimaryContractRequestRequiredSummaryRule rule = new PrimaryContractRequestRequiredSummaryRule("primary contract request needs this field");
        PrimaryContractRequest item = PrimaryContractRequests.newPrimaryContractRequest("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
