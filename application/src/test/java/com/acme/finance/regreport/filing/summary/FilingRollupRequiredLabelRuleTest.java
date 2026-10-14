package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingRollupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FilingRollupRequiredLabelRule rule = new FilingRollupRequiredLabelRule("filing rollup needs this field");
        FilingRollup item = FilingRollups.newFilingRollup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
