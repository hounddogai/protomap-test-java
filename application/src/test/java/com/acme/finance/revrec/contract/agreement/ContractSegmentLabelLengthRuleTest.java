package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractSegmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ContractSegmentLabelLengthRule rule = new ContractSegmentLabelLengthRule(3600);
        ContractSegment item = ContractSegments.newContractSegment("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
