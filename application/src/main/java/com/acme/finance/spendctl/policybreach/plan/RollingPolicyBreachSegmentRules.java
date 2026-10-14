package com.acme.finance.spendctl.policybreach.plan;

import java.util.ArrayList;
import java.util.List;

public final class RollingPolicyBreachSegmentRules {
    private RollingPolicyBreachSegmentRules() {}

    public static RollingPolicyBreachSegmentValidator defaultRollingPolicyBreachSegmentValidator() {
        return new RollingPolicyBreachSegmentValidator(
                new ArrayList<>(List.of(
                        new RollingPolicyBreachSegmentRequiredCodeRule("rolling policy breach segment needs a value"),
                        new RollingPolicyBreachSegmentRequiredCountryRule("rolling policy breach segment needs an entry"),
                        new RollingPolicyBreachSegmentRequiredLabelRule("rolling policy breach segment needs this field"))));
    }
}
