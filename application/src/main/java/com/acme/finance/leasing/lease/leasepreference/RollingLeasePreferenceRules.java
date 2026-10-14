package com.acme.finance.leasing.lease.leasepreference;

import java.util.ArrayList;
import java.util.List;

public final class RollingLeasePreferenceRules {
    private RollingLeasePreferenceRules() {}

    public static RollingLeasePreferenceValidator defaultRollingLeasePreferenceValidator() {
        return new RollingLeasePreferenceValidator(
                new ArrayList<>(List.of(
                        new RollingLeasePreferenceCodePrefixRule("ACM"),
                        new RollingLeasePreferenceNameLengthRule(1000),
                        new RollingLeasePreferenceTitleLengthRule(80),
                        new RollingLeasePreferenceLimitRangeRule(32, 255),
                        new RollingLeasePreferenceAllowedNameRule(new ArrayList<>()),
                        new RollingLeasePreferenceCodeLengthRule(3600))));
    }
}
