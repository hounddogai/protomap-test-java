package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredContractQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredContractQuotaRequiredCodeRule rule = new TieredContractQuotaRequiredCodeRule("tiered contract quota needs a value");
        TieredContractQuota item = TieredContractQuotas.newTieredContractQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
