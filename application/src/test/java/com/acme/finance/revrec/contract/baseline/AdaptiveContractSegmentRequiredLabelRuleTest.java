package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveContractSegmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AdaptiveContractSegmentRequiredLabelRule rule = new AdaptiveContractSegmentRequiredLabelRule("adaptive contract segment needs an entry");
        AdaptiveContractSegment item = AdaptiveContractSegments.newAdaptiveContractSegment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
