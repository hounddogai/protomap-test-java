package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationQuotaRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        EliminationQuotaRequiredFiscalPeriodRule rule = new EliminationQuotaRequiredFiscalPeriodRule("elimination quota needs an entry");
        EliminationQuota item = EliminationQuotas.newEliminationQuota("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
