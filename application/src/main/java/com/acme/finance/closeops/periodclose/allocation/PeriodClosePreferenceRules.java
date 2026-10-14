package com.acme.finance.closeops.periodclose.allocation;

import java.util.ArrayList;
import java.util.List;

public final class PeriodClosePreferenceRules {
    private PeriodClosePreferenceRules() {}

    public static PeriodClosePreferenceValidator defaultPeriodClosePreferenceValidator() {
        return new PeriodClosePreferenceValidator(
                new ArrayList<>(List.of(
                        new PeriodClosePreferenceCodePrefixRule("OPS"),
                        new PeriodClosePreferenceRequiredUnitRule("period close preference needs a value"),
                        new PeriodClosePreferenceCodeLengthRule(80))));
    }
}
