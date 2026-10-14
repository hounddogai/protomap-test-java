package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public final class PrimarySweepTierRules {
    private PrimarySweepTierRules() {}

    public static PrimarySweepTierValidator defaultPrimarySweepTierValidator() {
        return new PrimarySweepTierValidator(
                new ArrayList<>(List.of(
                        new PrimarySweepTierRequiredLabelRule("primary sweep tier needs this field"),
                        new PrimarySweepTierBudgetRangeRule(2.4, 2044.7),
                        new PrimarySweepTierCodeLengthRule(16),
                        new PrimarySweepTierCodePrefixRule("ACM"))));
    }
}
