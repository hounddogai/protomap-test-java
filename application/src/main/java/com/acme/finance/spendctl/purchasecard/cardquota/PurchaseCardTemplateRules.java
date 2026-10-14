package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardTemplateRules {
    private PurchaseCardTemplateRules() {}

    public static PurchaseCardTemplateValidator defaultPurchaseCardTemplateValidator() {
        return new PurchaseCardTemplateValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardTemplateEntityCodeLengthRule(1000),
                        new PurchaseCardTemplateLabelLengthRule(3600),
                        new PurchaseCardTemplateCodeLengthRule(80),
                        new PurchaseCardTemplateRequiredLabelRule("purchase card template needs a value"),
                        new PurchaseCardTemplateRequiredCodeRule("purchase card template needs this field"),
                        new PurchaseCardTemplateInterestRateRangeRule(5.9, 3068.0))));
    }
}
