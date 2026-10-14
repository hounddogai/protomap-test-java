package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        EliminationQuotaCodeLengthRule rule = new EliminationQuotaCodeLengthRule(1000);
        EliminationQuota item = EliminationQuotas.newEliminationQuota("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
