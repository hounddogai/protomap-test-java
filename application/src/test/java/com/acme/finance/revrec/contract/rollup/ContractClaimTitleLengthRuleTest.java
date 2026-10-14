package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractClaimTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ContractClaimTitleLengthRule rule = new ContractClaimTitleLengthRule(86400);
        ContractClaim item = ContractClaims.newContractClaim("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
