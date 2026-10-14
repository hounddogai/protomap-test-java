package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredContractQuotaDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        TieredContractQuotaDescriptionLengthRule rule = new TieredContractQuotaDescriptionLengthRule(64);
        TieredContractQuota item = TieredContractQuotas.newTieredContractQuota("x", "y");
        item.setDescription("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
