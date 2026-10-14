package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredContractQuotaLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TieredContractQuotaLabelLengthRule rule = new TieredContractQuotaLabelLengthRule(1000);
        TieredContractQuota item = TieredContractQuotas.newTieredContractQuota("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
