package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveContractSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveContractSegmentRequiredCodeRule rule = new AdaptiveContractSegmentRequiredCodeRule("adaptive contract segment needs an entry");
        AdaptiveContractSegment item = AdaptiveContractSegments.newAdaptiveContractSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
