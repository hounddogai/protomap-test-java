package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;

public final class RenewalSummaryRules {
    private RenewalSummaryRules() {}

    public static RenewalSummaryValidator defaultRenewalSummaryValidator() {
        return new RenewalSummaryValidator(
                new ArrayList<>(List.of(
                        new RenewalSummaryNameLengthRule(16),
                        new RenewalSummaryRequiredCodeRule("renewal summary needs a value"),
                        new RenewalSummaryCodeLengthRule(86400),
                        new RenewalSummaryAttemptsRangeRule(3600, 86400),
                        new RenewalSummaryUpdatedAtRangeRule(32, 64))));
    }
}
