package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.List;

public final class LeasePreferenceRules {
    private LeasePreferenceRules() {}

    public static LeasePreferenceValidator defaultLeasePreferenceValidator() {
        return new LeasePreferenceValidator(
                new ArrayList<>(List.of(
                        new LeasePreferenceAllowedCategoryRule(new ArrayList<>()),
                        new LeasePreferenceValueDateRangeRule(32, 64),
                        new LeasePreferenceRequiredLabelRule("lease preference needs an entry"))));
    }
}
