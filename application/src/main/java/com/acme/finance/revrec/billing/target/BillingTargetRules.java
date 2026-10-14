package com.acme.finance.revrec.billing.target;

import java.util.ArrayList;
import java.util.List;

public final class BillingTargetRules {
    private BillingTargetRules() {}

    public static BillingTargetValidator defaultBillingTargetValidator() {
        return new BillingTargetValidator(
                new ArrayList<>(List.of(
                        new BillingTargetRateRangeRule(8.3, 4621.5),
                        new BillingTargetRequiredLabelRule("billing target needs this field"),
                        new BillingTargetPinnedGuardRule(80),
                        new BillingTargetEntityCodeLengthRule(80),
                        new BillingTargetCodeLengthRule(3600))));
    }
}
