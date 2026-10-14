package com.acme.finance.leasing.renewal.policy;

import java.util.ArrayList;
import java.util.List;

public final class RenewalEstimateRules {
    private RenewalEstimateRules() {}

    public static RenewalEstimateValidator defaultRenewalEstimateValidator() {
        return new RenewalEstimateValidator(
                new ArrayList<>(List.of(
                        new RenewalEstimateRevisionRangeRule(64, 120),
                        new RenewalEstimateTenorDaysRangeRule(64, 120),
                        new RenewalEstimateTimezoneLengthRule(32),
                        new RenewalEstimateTitleLengthRule(255),
                        new RenewalEstimateActiveGuardRule(16))));
    }
}
