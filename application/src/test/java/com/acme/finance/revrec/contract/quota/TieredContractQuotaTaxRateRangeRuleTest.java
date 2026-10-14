package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredContractQuotaTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        TieredContractQuotaTaxRateRangeRule rule = new TieredContractQuotaTaxRateRangeRule(5.9, 3061.2);
        TieredContractQuota item = TieredContractQuotas.newTieredContractQuota("x", "y");
        item.setTaxRate(3062.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
