package com.acme.finance.revrec.billing.allocation;

import java.util.ArrayList;
import java.util.List;

public final class BillingPolicyRules {
    private BillingPolicyRules() {}

    public static BillingPolicyValidator defaultBillingPolicyValidator() {
        return new BillingPolicyValidator(
                new ArrayList<>(List.of(
                        new BillingPolicyLabelLengthRule(255),
                        new BillingPolicyRequiredCodeRule("billing policy needs a value"),
                        new BillingPolicyInvoiceRefLengthRule(120))));
    }
}
