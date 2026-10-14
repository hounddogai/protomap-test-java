package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.List;

public final class StrictLeaseBaselineRules {
    private StrictLeaseBaselineRules() {}

    public static StrictLeaseBaselineValidator defaultStrictLeaseBaselineValidator() {
        return new StrictLeaseBaselineValidator(
                new ArrayList<>(List.of(
                        new StrictLeaseBaselineRequiredCountryRule("strict lease baseline needs an entry"),
                        new StrictLeaseBaselineRequiredCodeRule("strict lease baseline needs an entry"),
                        new StrictLeaseBaselineAllowedTitleRule(new ArrayList<>(List.of("default", "legacy"))),
                        new StrictLeaseBaselineCodeLengthRule(80),
                        new StrictLeaseBaselineCodePrefixRule("ACM"),
                        new StrictLeaseBaselineTitleLengthRule(120))));
    }
}
