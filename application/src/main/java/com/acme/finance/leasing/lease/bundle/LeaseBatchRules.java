package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;

public final class LeaseBatchRules {
    private LeaseBatchRules() {}

    public static LeaseBatchValidator defaultLeaseBatchValidator() {
        return new LeaseBatchValidator(
                new ArrayList<>(List.of(
                        new LeaseBatchTenorDaysRangeRule(80, 86400),
                        new LeaseBatchCreatedAtRangeRule(80, 86400),
                        new LeaseBatchCodePrefixRule("X"))));
    }
}
