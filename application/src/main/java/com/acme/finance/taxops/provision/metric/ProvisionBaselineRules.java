package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionBaselineRules {
    private ProvisionBaselineRules() {}

    public static ProvisionBaselineValidator defaultProvisionBaselineValidator() {
        return new ProvisionBaselineValidator(
                new ArrayList<>(List.of(
                        new ProvisionBaselineAttemptsRangeRule(255, 3600),
                        new ProvisionBaselineCodePrefixRule("ACM"),
                        new ProvisionBaselineActiveGuardRule(32),
                        new ProvisionBaselineRequiredCodeRule("provision baseline needs this field"))));
    }
}
