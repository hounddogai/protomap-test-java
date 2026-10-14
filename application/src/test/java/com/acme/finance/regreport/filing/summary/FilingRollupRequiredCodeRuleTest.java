package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingRollupRequiredCodeRule rule = new FilingRollupRequiredCodeRule("filing rollup needs an entry");
        FilingRollup item = FilingRollups.newFilingRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
