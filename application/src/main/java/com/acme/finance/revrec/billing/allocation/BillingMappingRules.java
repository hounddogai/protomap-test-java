package com.acme.finance.revrec.billing.allocation;

import java.util.ArrayList;
import java.util.List;

public final class BillingMappingRules {
    private BillingMappingRules() {}

    public static BillingMappingValidator defaultBillingMappingValidator() {
        return new BillingMappingValidator(
                new ArrayList<>(List.of(
                        new BillingMappingRequiredNameRule("billing mapping needs an entry"),
                        new BillingMappingRequiredSourceRule("billing mapping needs a value"),
                        new BillingMappingDescriptionLengthRule(16),
                        new BillingMappingRequiredCodeRule("billing mapping needs an entry"))));
    }
}
