package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.List;

public final class LeaseEntryRules {
    private LeaseEntryRules() {}

    public static LeaseEntryValidator defaultLeaseEntryValidator() {
        return new LeaseEntryValidator(
                new ArrayList<>(List.of(
                        new LeaseEntryGlAccountLengthRule(120),
                        new LeaseEntryLimitRangeRule(64, 80),
                        new LeaseEntryRequiredGlAccountRule("lease entry needs this field"),
                        new LeaseEntryRatioRangeRule(3.4, 3216.3),
                        new LeaseEntryNameLengthRule(16),
                        new LeaseEntryAllowedNameRule(new ArrayList<>()))));
    }
}
