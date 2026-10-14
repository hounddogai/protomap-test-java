package com.acme.finance.regreport.filing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingWindowRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        FilingWindowRequiredEntityCodeRule rule = new FilingWindowRequiredEntityCodeRule("filing window needs an entry");
        FilingWindow item = FilingWindows.newFilingWindow("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
