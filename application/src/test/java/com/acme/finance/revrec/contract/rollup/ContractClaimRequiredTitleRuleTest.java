package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractClaimRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ContractClaimRequiredTitleRule rule = new ContractClaimRequiredTitleRule("contract claim needs this field");
        ContractClaim item = ContractClaims.newContractClaim("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
