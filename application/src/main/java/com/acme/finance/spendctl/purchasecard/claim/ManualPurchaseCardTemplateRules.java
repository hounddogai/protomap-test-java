package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public final class ManualPurchaseCardTemplateRules {
    private ManualPurchaseCardTemplateRules() {}

    public static ManualPurchaseCardTemplateValidator defaultManualPurchaseCardTemplateValidator() {
        return new ManualPurchaseCardTemplateValidator(
                new ArrayList<>(List.of(
                        new ManualPurchaseCardTemplateAllowedCodeRule(new ArrayList<>(List.of("batched", "weighted"))),
                        new ManualPurchaseCardTemplateCurrencyLengthRule(64),
                        new ManualPurchaseCardTemplateRequiredLabelRule("manual purchase card template needs this field"))));
    }
}
