package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public final class ManualPolicyBreachOverrideRules {
    private ManualPolicyBreachOverrideRules() {}

    public static ManualPolicyBreachOverrideValidator defaultManualPolicyBreachOverrideValidator() {
        return new ManualPolicyBreachOverrideValidator(
                new ArrayList<>(List.of(
                        new ManualPolicyBreachOverrideRequiredCodeRule("manual policy breach override needs an entry"),
                        new ManualPolicyBreachOverrideWindowDaysRangeRule(80, 120),
                        new ManualPolicyBreachOverrideCreatedAtRangeRule(120, 120),
                        new ManualPolicyBreachOverrideCodePrefixRule("OPS"),
                        new ManualPolicyBreachOverrideRequiredLabelRule("manual policy breach override needs an entry"))));
    }
}
