package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractSegmentValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        ContractSegmentValueDateRangeRule rule = new ContractSegmentValueDateRangeRule(16, 255);
        ContractSegment item = ContractSegments.newContractSegment("x", "y");
        item.setValueDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
