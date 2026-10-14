package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnRecordRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        StatutoryReturnRecordRequiredSourceRule rule = new StatutoryReturnRecordRequiredSourceRule("statutory return record needs an entry");
        StatutoryReturnRecord item = StatutoryReturnRecords.newStatutoryReturnRecord("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
