package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractGroupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ContractGroupLabelLengthRule rule = new ContractGroupLabelLengthRule(3600);
        ContractGroup item = ContractGroups.newContractGroup("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
