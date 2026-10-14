package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractSegmentTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        ContractSegmentTenorDaysRangeRule rule = new ContractSegmentTenorDaysRangeRule(32, 255);
        ContractSegment item = ContractSegments.newContractSegment("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
