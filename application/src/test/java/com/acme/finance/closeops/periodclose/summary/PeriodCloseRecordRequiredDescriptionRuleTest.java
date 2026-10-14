package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseRecordRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        PeriodCloseRecordRequiredDescriptionRule rule = new PeriodCloseRecordRequiredDescriptionRule("period close record needs an entry");
        PeriodCloseRecord item = PeriodCloseRecords.newPeriodCloseRecord("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
