package com.acme.finance.taxops.filing.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAdjustmentRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        FilingAdjustmentRequiredCounterpartyRule rule = new FilingAdjustmentRequiredCounterpartyRule("filing adjustment needs an entry");
        FilingAdjustment item = FilingAdjustments.newFilingAdjustment("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
