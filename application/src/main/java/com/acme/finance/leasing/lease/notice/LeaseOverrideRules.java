package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;

public final class LeaseOverrideRules {
    private LeaseOverrideRules() {}

    public static LeaseOverrideValidator defaultLeaseOverrideValidator() {
        return new LeaseOverrideValidator(
                new ArrayList<>(List.of(
                        new LeaseOverrideInterestRateRangeRule(3.1, 779.5),
                        new LeaseOverrideRequiredOwnerIdRule("lease override needs a value"),
                        new LeaseOverrideVersionRangeRule(16, 255),
                        new LeaseOverrideOwnerIdLengthRule(80))));
    }
}
