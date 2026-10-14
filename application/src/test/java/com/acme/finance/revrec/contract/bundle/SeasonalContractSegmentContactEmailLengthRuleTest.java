package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalContractSegmentContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        SeasonalContractSegmentContactEmailLengthRule rule = new SeasonalContractSegmentContactEmailLengthRule(86400);
        SeasonalContractSegment item = SeasonalContractSegments.newSeasonalContractSegment("x", "y");
        item.setContactEmail("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
