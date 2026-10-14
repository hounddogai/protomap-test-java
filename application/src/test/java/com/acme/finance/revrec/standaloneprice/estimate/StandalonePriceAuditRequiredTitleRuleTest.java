package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceAuditRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StandalonePriceAuditRequiredTitleRule rule = new StandalonePriceAuditRequiredTitleRule("standalone price audit needs this field");
        StandalonePriceAudit item = StandalonePriceAudits.newStandalonePriceAudit("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
