package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;

public final class LegacyRenewalCycleRules {
    private LegacyRenewalCycleRules() {}

    public static LegacyRenewalCycleValidator defaultLegacyRenewalCycleValidator() {
        return new LegacyRenewalCycleValidator(
                new ArrayList<>(List.of(
                        new LegacyRenewalCycleCodeLengthRule(86400),
                        new LegacyRenewalCycleRequiredCodeRule("legacy renewal cycle needs an entry"),
                        new LegacyRenewalCycleVersionRangeRule(120, 1000),
                        new LegacyRenewalCycleTenorDaysRangeRule(80, 3600))));
    }
}
