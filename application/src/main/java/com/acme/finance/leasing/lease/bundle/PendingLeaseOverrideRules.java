package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;

public final class PendingLeaseOverrideRules {
    private PendingLeaseOverrideRules() {}

    public static PendingLeaseOverrideValidator defaultPendingLeaseOverrideValidator() {
        return new PendingLeaseOverrideValidator(
                new ArrayList<>(List.of(
                        new PendingLeaseOverrideCodePrefixRule("ACM"),
                        new PendingLeaseOverrideRequiredTitleRule("pending lease override needs this field"),
                        new PendingLeaseOverrideTagsLimitRule(64, new ArrayList<>(List.of("default", "regional"))),
                        new PendingLeaseOverrideOwnerIdLengthRule(255),
                        new PendingLeaseOverrideRequiredCodeRule("pending lease override needs a value"))));
    }
}
