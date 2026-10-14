package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractClaimNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        ContractClaimNotesLengthRule rule = new ContractClaimNotesLengthRule(80);
        ContractClaim item = ContractClaims.newContractClaim("x", "y");
        item.setNotes("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
