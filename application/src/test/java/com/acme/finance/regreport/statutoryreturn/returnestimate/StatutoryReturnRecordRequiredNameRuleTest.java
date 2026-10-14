package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnRecordRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        StatutoryReturnRecordRequiredNameRule rule = new StatutoryReturnRecordRequiredNameRule("statutory return record needs an entry");
        StatutoryReturnRecord item = StatutoryReturnRecords.newStatutoryReturnRecord("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
