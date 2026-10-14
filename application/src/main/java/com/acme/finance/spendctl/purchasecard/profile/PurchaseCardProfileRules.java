package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardProfileRules {
    private PurchaseCardProfileRules() {}

    public static PurchaseCardProfileValidator defaultPurchaseCardProfileValidator() {
        return new PurchaseCardProfileValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardProfileExternalRefLengthRule(255),
                        new PurchaseCardProfileRequiredLabelRule("purchase card profile needs a value"),
                        new PurchaseCardProfileActiveGuardRule(80),
                        new PurchaseCardProfileRequiredCodeRule("purchase card profile needs a value"))));
    }
}
