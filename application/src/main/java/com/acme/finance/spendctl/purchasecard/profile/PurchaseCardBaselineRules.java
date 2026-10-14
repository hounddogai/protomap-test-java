package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardBaselineRules {
    private PurchaseCardBaselineRules() {}

    public static PurchaseCardBaselineValidator defaultPurchaseCardBaselineValidator() {
        return new PurchaseCardBaselineValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardBaselineRequiredUnitRule("purchase card baseline needs this field"),
                        new PurchaseCardBaselineCodeLengthRule(3600),
                        new PurchaseCardBaselineNameLengthRule(255))));
    }
}
