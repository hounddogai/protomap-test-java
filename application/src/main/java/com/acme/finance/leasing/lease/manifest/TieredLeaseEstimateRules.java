package com.acme.finance.leasing.lease.manifest;

import java.util.ArrayList;
import java.util.List;

public final class TieredLeaseEstimateRules {
    private TieredLeaseEstimateRules() {}

    public static TieredLeaseEstimateValidator defaultTieredLeaseEstimateValidator() {
        return new TieredLeaseEstimateValidator(
                new ArrayList<>(List.of(
                        new TieredLeaseEstimateSourceLengthRule(120),
                        new TieredLeaseEstimateContactEmailLengthRule(120),
                        new TieredLeaseEstimateTitleLengthRule(64))));
    }
}
