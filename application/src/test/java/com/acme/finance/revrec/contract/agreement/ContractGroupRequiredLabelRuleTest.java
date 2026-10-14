package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractGroupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ContractGroupRequiredLabelRule rule = new ContractGroupRequiredLabelRule("contract group needs a value");
        ContractGroup item = ContractGroups.newContractGroup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
