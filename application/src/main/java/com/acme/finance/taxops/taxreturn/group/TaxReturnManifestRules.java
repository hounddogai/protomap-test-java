package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnManifestRules {
    private TaxReturnManifestRules() {}

    public static TaxReturnManifestValidator defaultTaxReturnManifestValidator() {
        return new TaxReturnManifestValidator(
                new ArrayList<>(List.of(
                        new TaxReturnManifestCategoryLengthRule(80),
                        new TaxReturnManifestAllowedRegionRule(new ArrayList<>(List.of("fallback", "fallback"))),
                        new TaxReturnManifestBudgetRangeRule(6.8, 2277.6),
                        new TaxReturnManifestNameLengthRule(3600),
                        new TaxReturnManifestRequiredUnitRule("tax return manifest needs an entry"))));
    }
}
