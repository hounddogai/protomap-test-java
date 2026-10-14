package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ContractClaimRequiredCodeRule rule = new ContractClaimRequiredCodeRule("contract claim needs a value");
        ContractClaim item = ContractClaims.newContractClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
