package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTaxLotAuditRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScheduledTaxLotAuditRequiredTitleRule rule = new ScheduledTaxLotAuditRequiredTitleRule("scheduled tax lot audit needs this field");
        ScheduledTaxLotAudit item = ScheduledTaxLotAudits.newScheduledTaxLotAudit("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
