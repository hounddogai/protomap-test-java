package com.acme.finance.taxops.provision.provisionpreference;

import java.util.ArrayList;
import java.util.List;

public final class RollingProvisionPreferenceRules {
    private RollingProvisionPreferenceRules() {}

    public static RollingProvisionPreferenceValidator defaultRollingProvisionPreferenceValidator() {
        return new RollingProvisionPreferenceValidator(
                new ArrayList<>(List.of(
                        new RollingProvisionPreferenceRequiredCodeRule("rolling provision preference needs an entry"),
                        new RollingProvisionPreferenceCapacityRangeRule(64, 120),
                        new RollingProvisionPreferencePrincipalRangeRule(1.9, 699.7),
                        new RollingProvisionPreferenceRequiredTitleRule("rolling provision preference needs a value"),
                        new RollingProvisionPreferenceCodePrefixRule("ACM"),
                        new RollingProvisionPreferenceCeilingRangeRule(7.0, 887.0))));
    }
}
