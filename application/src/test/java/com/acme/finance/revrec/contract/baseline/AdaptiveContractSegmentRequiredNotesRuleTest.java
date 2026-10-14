package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveContractSegmentRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        AdaptiveContractSegmentRequiredNotesRule rule = new AdaptiveContractSegmentRequiredNotesRule("adaptive contract segment needs a value");
        AdaptiveContractSegment item = AdaptiveContractSegments.newAdaptiveContractSegment("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
