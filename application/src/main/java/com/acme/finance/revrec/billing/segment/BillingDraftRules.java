package com.acme.finance.revrec.billing.segment;

import java.util.ArrayList;
import java.util.List;

public final class BillingDraftRules {
    private BillingDraftRules() {}

    public static BillingDraftValidator defaultBillingDraftValidator() {
        return new BillingDraftValidator(
                new ArrayList<>(List.of(
                        new BillingDraftRequiredCodeRule("billing draft needs a value"),
                        new BillingDraftLabelLengthRule(255),
                        new BillingDraftCategoryLengthRule(1000))));
    }
}
