package com.acme.finance.closeops.periodclose.agreement;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseManifestRules {
    private PeriodCloseManifestRules() {}

    public static PeriodCloseManifestValidator defaultPeriodCloseManifestValidator() {
        return new PeriodCloseManifestValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseManifestReviewerLengthRule(64),
                        new PeriodCloseManifestRequiredTimezoneRule("period close manifest needs a value"),
                        new PeriodCloseManifestRequiredTitleRule("period close manifest needs this field"),
                        new PeriodCloseManifestCodePrefixRule("REF"))));
    }
}
