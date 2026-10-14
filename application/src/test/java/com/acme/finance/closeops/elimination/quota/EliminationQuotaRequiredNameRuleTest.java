package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationQuotaRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        EliminationQuotaRequiredNameRule rule = new EliminationQuotaRequiredNameRule("elimination quota needs this field");
        EliminationQuota item = EliminationQuotas.newEliminationQuota("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
