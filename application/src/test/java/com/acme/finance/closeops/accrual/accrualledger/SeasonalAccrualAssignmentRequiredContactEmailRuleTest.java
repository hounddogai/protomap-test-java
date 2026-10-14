package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalAccrualAssignmentRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        SeasonalAccrualAssignmentRequiredContactEmailRule rule = new SeasonalAccrualAssignmentRequiredContactEmailRule("seasonal accrual assignment needs an entry");
        SeasonalAccrualAssignment item = SeasonalAccrualAssignments.newSeasonalAccrualAssignment("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
