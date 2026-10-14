package com.acme.finance.taxops.provision.provisionpreference;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionVarianceRules {
    private ProvisionVarianceRules() {}

    public static ProvisionVarianceValidator defaultProvisionVarianceValidator() {
        return new ProvisionVarianceValidator(
                new ArrayList<>(List.of(
                        new ProvisionVarianceCapacityRangeRule(80, 120),
                        new ProvisionVarianceAllowedLocaleRule(new ArrayList<>(List.of("default"))),
                        new ProvisionVarianceBookingDateRangeRule(255, 255),
                        new ProvisionVarianceRequiredTitleRule("provision variance needs this field"),
                        new ProvisionVarianceCodeLengthRule(16),
                        new ProvisionVarianceRequiredRegionRule("provision variance needs a value"))));
    }
}
