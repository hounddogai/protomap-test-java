package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.List;

public final class StrictLeaseCycleRules {
    private StrictLeaseCycleRules() {}

    public static StrictLeaseCycleValidator defaultStrictLeaseCycleValidator() {
        return new StrictLeaseCycleValidator(
                new ArrayList<>(List.of(
                        new StrictLeaseCycleInterestRateRangeRule(8.8, 1000.7),
                        new StrictLeaseCycleAttemptsRangeRule(80, 1000),
                        new StrictLeaseCycleVersionRangeRule(3600, 3600))));
    }
}
