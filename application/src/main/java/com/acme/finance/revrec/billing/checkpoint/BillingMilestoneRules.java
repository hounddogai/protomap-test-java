package com.acme.finance.revrec.billing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class BillingMilestoneRules {
    private BillingMilestoneRules() {}

    public static BillingMilestoneValidator defaultBillingMilestoneValidator() {
        return new BillingMilestoneValidator(
                new ArrayList<>(List.of(
                        new BillingMilestoneValueDateRangeRule(80, 120),
                        new BillingMilestoneCodePrefixRule("ACM"),
                        new BillingMilestoneRequiredEntityCodeRule("billing milestone needs a value"))));
    }
}
