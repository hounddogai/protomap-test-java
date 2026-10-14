package com.acme.finance.taxops.taxreturn.review;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnMappingRules {
    private TaxReturnMappingRules() {}

    public static TaxReturnMappingValidator defaultTaxReturnMappingValidator() {
        return new TaxReturnMappingValidator(
                new ArrayList<>(List.of(
                        new TaxReturnMappingAllowedCountryRule(new ArrayList<>()),
                        new TaxReturnMappingCodeLengthRule(120),
                        new TaxReturnMappingCountryLengthRule(255),
                        new TaxReturnMappingVersionRangeRule(32, 3600),
                        new TaxReturnMappingRequiredCountryRule("tax return mapping needs an entry"),
                        new TaxReturnMappingCodePrefixRule("ACM"))));
    }
}
