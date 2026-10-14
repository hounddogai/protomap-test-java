package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationQuotaRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        EliminationQuotaRequiredLedgerCodeRule rule = new EliminationQuotaRequiredLedgerCodeRule("elimination quota needs a value");
        EliminationQuota item = EliminationQuotas.newEliminationQuota("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
