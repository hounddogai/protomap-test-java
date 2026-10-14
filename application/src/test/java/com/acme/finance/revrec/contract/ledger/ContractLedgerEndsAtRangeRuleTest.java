package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractLedgerEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ContractLedgerEndsAtRangeRule rule = new ContractLedgerEndsAtRangeRule(3600, 86400);
        ContractLedger item = ContractLedgers.newContractLedger("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
