package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredContractQuotaPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        TieredContractQuotaPriorityRangeRule rule = new TieredContractQuotaPriorityRangeRule(64, 120);
        TieredContractQuota item = TieredContractQuotas.newTieredContractQuota("x", "y");
        item.setPriority(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
