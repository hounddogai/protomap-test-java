package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledPurchaseCardBundleRules {
    private ScheduledPurchaseCardBundleRules() {}

    public static ScheduledPurchaseCardBundleValidator defaultScheduledPurchaseCardBundleValidator() {
        return new ScheduledPurchaseCardBundleValidator(
                new ArrayList<>(List.of(
                        new ScheduledPurchaseCardBundleRequiredNameRule("scheduled purchase card bundle needs this field"),
                        new ScheduledPurchaseCardBundleCounterpartyLengthRule(3600),
                        new ScheduledPurchaseCardBundleCodeLengthRule(1000),
                        new ScheduledPurchaseCardBundleRequiredCounterpartyRule("scheduled purchase card bundle needs a value"),
                        new ScheduledPurchaseCardBundleCodePrefixRule("X"),
                        new ScheduledPurchaseCardBundleUnitLengthRule(86400))));
    }
}
