package com.acme.finance.revrec.billing.notice;

import java.util.ArrayList;
import java.util.List;

public final class BillingEntryRules {
    private BillingEntryRules() {}

    public static BillingEntryValidator defaultBillingEntryValidator() {
        return new BillingEntryValidator(
                new ArrayList<>(List.of(
                        new BillingEntryAllowedSourceRule(new ArrayList<>(List.of("seasonal", "strict", "rolling"))),
                        new BillingEntryRequiredCounterpartyRule("billing entry needs a value"),
                        new BillingEntryRequiredLabelRule("billing entry needs this field"),
                        new BillingEntryCodeLengthRule(120),
                        new BillingEntryCounterpartyLengthRule(3600),
                        new BillingEntryLabelLengthRule(86400))));
    }
}
