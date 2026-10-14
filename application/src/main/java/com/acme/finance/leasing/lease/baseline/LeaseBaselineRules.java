package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;

public final class LeaseBaselineRules {
    private LeaseBaselineRules() {}

    public static LeaseBaselineValidator defaultLeaseBaselineValidator() {
        return new LeaseBaselineValidator(
                new ArrayList<>(List.of(
                        new LeaseBaselineChecksumLengthRule(16),
                        new LeaseBaselineNameLengthRule(86400),
                        new LeaseBaselineRequiredCodeRule("lease baseline needs an entry"))));
    }
}
