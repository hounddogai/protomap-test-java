package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualNavRecordRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        ManualNavRecordRequiredCounterpartyRule rule = new ManualNavRecordRequiredCounterpartyRule("manual nav record needs an entry");
        ManualNavRecord item = ManualNavRecords.newManualNavRecord("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
