package com.acme.finance.revrec.contract.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractProfileRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        ContractProfileRequiredChecksumRule rule = new ContractProfileRequiredChecksumRule("contract profile needs a value");
        ContractProfile item = ContractProfiles.newContractProfile("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
