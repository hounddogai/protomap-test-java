package com.acme.finance.leasing.lease.leaserollup;

import java.util.ArrayList;
import java.util.List;

public final class TieredLeaseRollupRules {
    private TieredLeaseRollupRules() {}

    public static TieredLeaseRollupValidator defaultTieredLeaseRollupValidator() {
        return new TieredLeaseRollupValidator(
                new ArrayList<>(List.of(
                        new TieredLeaseRollupFloorValueRangeRule(3.0, 305.3),
                        new TieredLeaseRollupCodeLengthRule(32),
                        new TieredLeaseRollupEndsAtRangeRule(80, 86400))));
    }
}
