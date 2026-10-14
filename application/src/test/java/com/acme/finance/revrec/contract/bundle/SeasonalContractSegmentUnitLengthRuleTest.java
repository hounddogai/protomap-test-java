package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalContractSegmentUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        SeasonalContractSegmentUnitLengthRule rule = new SeasonalContractSegmentUnitLengthRule(120);
        SeasonalContractSegment item = SeasonalContractSegments.newSeasonalContractSegment("x", "y");
        item.setUnit("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
