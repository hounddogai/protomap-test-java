package com.acme.finance.regreport.validation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationSnapshotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ValidationSnapshotRequiredTitleRule rule = new ValidationSnapshotRequiredTitleRule("validation snapshot needs a value");
        ValidationSnapshot item = ValidationSnapshots.newValidationSnapshot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
