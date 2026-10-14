package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnVarianceRules {
    private TaxReturnVarianceRules() {}

    public static TaxReturnVarianceValidator defaultTaxReturnVarianceValidator() {
        return new TaxReturnVarianceValidator(
                new ArrayList<>(List.of(
                        new TaxReturnVarianceCountryLengthRule(86400),
                        new TaxReturnVariancePrincipalRangeRule(1.8, 3830.4),
                        new TaxReturnVarianceRequiredCodeRule("tax return variance needs this field"),
                        new TaxReturnVarianceRequiredOwnerIdRule("tax return variance needs a value"))));
    }
}
