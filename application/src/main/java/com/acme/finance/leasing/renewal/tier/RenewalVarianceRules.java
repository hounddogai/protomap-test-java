package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;

public final class RenewalVarianceRules {
    private RenewalVarianceRules() {}

    public static RenewalVarianceValidator defaultRenewalVarianceValidator() {
        return new RenewalVarianceValidator(
                new ArrayList<>(List.of(
                        new RenewalVarianceFxRateRangeRule(5.9, 3763.4),
                        new RenewalVarianceCostRangeRule(1.2, 1461.5),
                        new RenewalVarianceTimezoneLengthRule(3600))));
    }
}
