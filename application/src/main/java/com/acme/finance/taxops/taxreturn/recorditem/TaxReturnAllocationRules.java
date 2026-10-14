package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnAllocationRules {
    private TaxReturnAllocationRules() {}

    public static TaxReturnAllocationValidator defaultTaxReturnAllocationValidator() {
        return new TaxReturnAllocationValidator(
                new ArrayList<>(List.of(
                        new TaxReturnAllocationCodeLengthRule(80),
                        new TaxReturnAllocationRequiredChecksumRule("tax return allocation needs an entry"),
                        new TaxReturnAllocationAllowedLabelRule(new ArrayList<>()),
                        new TaxReturnAllocationVersionRangeRule(80, 80))));
    }
}
