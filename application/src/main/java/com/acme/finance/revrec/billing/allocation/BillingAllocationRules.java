package com.acme.finance.revrec.billing.allocation;

import java.util.ArrayList;
import java.util.List;

public final class BillingAllocationRules {
    private BillingAllocationRules() {}

    public static BillingAllocationValidator defaultBillingAllocationValidator() {
        return new BillingAllocationValidator(
                new ArrayList<>(List.of(
                        new BillingAllocationRequiredCountryRule("billing allocation needs a value"),
                        new BillingAllocationRequiredEntityCodeRule("billing allocation needs an entry"),
                        new BillingAllocationCodeLengthRule(32),
                        new BillingAllocationScoreRangeRule(4.8, 4658.7),
                        new BillingAllocationCountryLengthRule(120))));
    }
}
