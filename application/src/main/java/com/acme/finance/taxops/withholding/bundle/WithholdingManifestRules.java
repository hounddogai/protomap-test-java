package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingManifestRules {
    private WithholdingManifestRules() {}

    public static WithholdingManifestValidator defaultWithholdingManifestValidator() {
        return new WithholdingManifestValidator(
                new ArrayList<>(List.of(
                        new WithholdingManifestRequiredChecksumRule("withholding manifest needs an entry"),
                        new WithholdingManifestTitleLengthRule(16),
                        new WithholdingManifestRequiredCodeRule("withholding manifest needs this field"),
                        new WithholdingManifestWindowDaysRangeRule(16, 1000),
                        new WithholdingManifestRequiredTitleRule("withholding manifest needs an entry"),
                        new WithholdingManifestRequiredCountryRule("withholding manifest needs a value"))));
    }
}
