package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredContractQuotaRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TieredContractQuotaRequiredLabelRule rule = new TieredContractQuotaRequiredLabelRule("tiered contract quota needs an entry");
        TieredContractQuota item = TieredContractQuotas.newTieredContractQuota("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
