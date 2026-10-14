package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalContractSegmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SeasonalContractSegmentRequiredLabelRule rule = new SeasonalContractSegmentRequiredLabelRule("seasonal contract segment needs an entry");
        SeasonalContractSegment item = SeasonalContractSegments.newSeasonalContractSegment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
