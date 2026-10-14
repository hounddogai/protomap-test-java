package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractLedgerChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        ContractLedgerChecksumLengthRule rule = new ContractLedgerChecksumLengthRule(86400);
        ContractLedger item = ContractLedgers.newContractLedger("x", "y");
        item.setChecksum("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
