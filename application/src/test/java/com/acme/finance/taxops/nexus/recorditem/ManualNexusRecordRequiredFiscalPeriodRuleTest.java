package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualNexusRecordRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        ManualNexusRecordRequiredFiscalPeriodRule rule = new ManualNexusRecordRequiredFiscalPeriodRule("manual nexus record needs this field");
        ManualNexusRecord item = ManualNexusRecords.newManualNexusRecord("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
