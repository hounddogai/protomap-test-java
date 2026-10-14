package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StandalonePriceAuditRequiredCodeRule rule = new StandalonePriceAuditRequiredCodeRule("standalone price audit needs an entry");
        StandalonePriceAudit item = StandalonePriceAudits.newStandalonePriceAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
