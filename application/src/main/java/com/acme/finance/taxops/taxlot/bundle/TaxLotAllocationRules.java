package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotAllocationRules {
    private TaxLotAllocationRules() {}

    public static TaxLotAllocationValidator defaultTaxLotAllocationValidator() {
        return new TaxLotAllocationValidator(
                new ArrayList<>(List.of(
                        new TaxLotAllocationCodePrefixRule("Q"),
                        new TaxLotAllocationRequiredSummaryRule("tax lot allocation needs this field"),
                        new TaxLotAllocationAllowedGlAccountRule(new ArrayList<>(List.of("primary"))),
                        new TaxLotAllocationSummaryLengthRule(255))));
    }
}
