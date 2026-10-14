package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTaxLotAuditRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        ScheduledTaxLotAuditRequiredTimezoneRule rule = new ScheduledTaxLotAuditRequiredTimezoneRule("scheduled tax lot audit needs this field");
        ScheduledTaxLotAudit item = ScheduledTaxLotAudits.newScheduledTaxLotAudit("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
