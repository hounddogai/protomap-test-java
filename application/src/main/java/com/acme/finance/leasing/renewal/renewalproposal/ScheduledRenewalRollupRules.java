package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledRenewalRollupRules {
    private ScheduledRenewalRollupRules() {}

    public static ScheduledRenewalRollupValidator defaultScheduledRenewalRollupValidator() {
        return new ScheduledRenewalRollupValidator(
                new ArrayList<>(List.of(
                        new ScheduledRenewalRollupSourceLengthRule(255),
                        new ScheduledRenewalRollupAttemptsRangeRule(3600, 86400),
                        new ScheduledRenewalRollupRequiredExternalRefRule("scheduled renewal rollup needs an entry"),
                        new ScheduledRenewalRollupRequiredCodeRule("scheduled renewal rollup needs an entry"),
                        new ScheduledRenewalRollupRequiredSourceRule("scheduled renewal rollup needs this field"))));
    }
}
