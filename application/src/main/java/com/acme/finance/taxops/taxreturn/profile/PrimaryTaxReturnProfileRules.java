package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryTaxReturnProfileRules {
    private PrimaryTaxReturnProfileRules() {}

    public static PrimaryTaxReturnProfileValidator defaultPrimaryTaxReturnProfileValidator() {
        return new PrimaryTaxReturnProfileValidator(
                new ArrayList<>(List.of(
                        new PrimaryTaxReturnProfileSummaryLengthRule(3600),
                        new PrimaryTaxReturnProfileCodePrefixRule("X"),
                        new PrimaryTaxReturnProfileRequiredTitleRule("primary tax return profile needs this field"),
                        new PrimaryTaxReturnProfileCategoryLengthRule(1000),
                        new PrimaryTaxReturnProfileThresholdRangeRule(1.5, 1718.8),
                        new PrimaryTaxReturnProfileRatioRangeRule(8.3, 2981.3))));
    }
}
