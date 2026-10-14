package com.acme.finance.revrec.contract.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractProfilePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        ContractProfilePrincipalRangeRule rule = new ContractProfilePrincipalRangeRule(0.2, 1727.9);
        ContractProfile item = ContractProfiles.newContractProfile("x", "y");
        item.setPrincipal(1729.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
