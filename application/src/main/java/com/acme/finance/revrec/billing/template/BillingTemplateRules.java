package com.acme.finance.revrec.billing.template;

import java.util.ArrayList;
import java.util.List;

public final class BillingTemplateRules {
    private BillingTemplateRules() {}

    public static BillingTemplateValidator defaultBillingTemplateValidator() {
        return new BillingTemplateValidator(
                new ArrayList<>(List.of(
                        new BillingTemplateRequiredNameRule("billing template needs an entry"),
                        new BillingTemplateCodeLengthRule(32),
                        new BillingTemplateRequiredNotesRule("billing template needs this field"),
                        new BillingTemplateRequiredCodeRule("billing template needs an entry"),
                        new BillingTemplateAllowedCodeRule(new ArrayList<>(List.of("default", "rolling"))),
                        new BillingTemplateAttemptsRangeRule(16, 255))));
    }
}
