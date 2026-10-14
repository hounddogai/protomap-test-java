package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalContractSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalContractSegmentRequiredCodeRule rule = new SeasonalContractSegmentRequiredCodeRule("seasonal contract segment needs this field");
        SeasonalContractSegment item = SeasonalContractSegments.newSeasonalContractSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
