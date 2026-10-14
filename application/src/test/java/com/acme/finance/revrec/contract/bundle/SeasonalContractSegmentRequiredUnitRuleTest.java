package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalContractSegmentRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        SeasonalContractSegmentRequiredUnitRule rule = new SeasonalContractSegmentRequiredUnitRule("seasonal contract segment needs a value");
        SeasonalContractSegment item = SeasonalContractSegments.newSeasonalContractSegment("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
