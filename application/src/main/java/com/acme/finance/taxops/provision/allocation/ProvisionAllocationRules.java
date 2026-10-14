package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionAllocationRules {
    private ProvisionAllocationRules() {}

    public static ProvisionAllocationValidator defaultProvisionAllocationValidator() {
        return new ProvisionAllocationValidator(
                new ArrayList<>(List.of(
                        new ProvisionAllocationTaxRateRangeRule(7.7, 340.4),
                        new ProvisionAllocationCountryLengthRule(255),
                        new ProvisionAllocationRequiredTitleRule("provision allocation needs this field"),
                        new ProvisionAllocationRequiredRegionRule("provision allocation needs this field"),
                        new ProvisionAllocationValueDateRangeRule(32, 64))));
    }
}
