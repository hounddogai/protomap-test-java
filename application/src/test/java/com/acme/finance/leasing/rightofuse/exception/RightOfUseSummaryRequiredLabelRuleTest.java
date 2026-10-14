package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseSummaryRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RightOfUseSummaryRequiredLabelRule rule = new RightOfUseSummaryRequiredLabelRule("right of use summary needs an entry");
        RightOfUseSummary item = RightOfUseSummaries.newRightOfUseSummary("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
