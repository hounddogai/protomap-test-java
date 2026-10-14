package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalProvisionBaselineRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        GlobalProvisionBaselineRequiredNotesRule rule = new GlobalProvisionBaselineRequiredNotesRule("global provision baseline needs a value");
        GlobalProvisionBaseline item = GlobalProvisionBaselines.newGlobalProvisionBaseline("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
