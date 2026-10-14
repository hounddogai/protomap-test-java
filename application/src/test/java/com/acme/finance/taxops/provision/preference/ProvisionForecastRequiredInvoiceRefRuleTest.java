package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionForecastRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        ProvisionForecastRequiredInvoiceRefRule rule = new ProvisionForecastRequiredInvoiceRefRule("provision forecast needs an entry");
        ProvisionForecast item = ProvisionForecasts.newProvisionForecast("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
