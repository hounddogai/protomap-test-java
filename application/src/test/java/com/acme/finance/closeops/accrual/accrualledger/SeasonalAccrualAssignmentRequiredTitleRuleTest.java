package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalAccrualAssignmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SeasonalAccrualAssignmentRequiredTitleRule rule = new SeasonalAccrualAssignmentRequiredTitleRule("seasonal accrual assignment needs a value");
        SeasonalAccrualAssignment item = SeasonalAccrualAssignments.newSeasonalAccrualAssignment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
