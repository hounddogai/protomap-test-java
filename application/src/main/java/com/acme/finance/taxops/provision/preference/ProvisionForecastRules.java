package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionForecastRules {
    private ProvisionForecastRules() {}

    public static ProvisionForecastValidator defaultProvisionForecastValidator() {
        return new ProvisionForecastValidator(
                new ArrayList<>(List.of(
                        new ProvisionForecastRequiredTitleRule("provision forecast needs an entry"),
                        new ProvisionForecastRequiredCodeRule("provision forecast needs this field"),
                        new ProvisionForecastRequiredInvoiceRefRule("provision forecast needs an entry"))));
    }
}
