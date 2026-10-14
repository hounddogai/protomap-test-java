package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalCreditLineSlotRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        RegionalCreditLineSlotRequiredFiscalPeriodRule rule = new RegionalCreditLineSlotRequiredFiscalPeriodRule("regional credit line slot needs an entry");
        RegionalCreditLineSlot item = RegionalCreditLineSlots.newRegionalCreditLineSlot("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
