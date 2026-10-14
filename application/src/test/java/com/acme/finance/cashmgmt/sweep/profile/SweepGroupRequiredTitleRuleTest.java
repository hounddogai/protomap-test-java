package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepGroupRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SweepGroupRequiredTitleRule rule = new SweepGroupRequiredTitleRule("sweep group needs an entry");
        SweepGroup item = SweepGroups.newSweepGroup("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
