package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;

public final class FilingAllocationRules {
    private FilingAllocationRules() {}

    public static FilingAllocationValidator defaultFilingAllocationValidator() {
        return new FilingAllocationValidator(
                new ArrayList<>(List.of(
                        new FilingAllocationRequiredCodeRule("filing allocation needs an entry"),
                        new FilingAllocationCodeLengthRule(3600),
                        new FilingAllocationCodePrefixRule("ACM"),
                        new FilingAllocationTaxRateRangeRule(9.1, 2510.6))));
    }
}
