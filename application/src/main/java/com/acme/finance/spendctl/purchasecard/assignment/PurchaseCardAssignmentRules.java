package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardAssignmentRules {
    private PurchaseCardAssignmentRules() {}

    public static PurchaseCardAssignmentValidator defaultPurchaseCardAssignmentValidator() {
        return new PurchaseCardAssignmentValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardAssignmentAllowedSourceRule(new ArrayList<>()),
                        new PurchaseCardAssignmentTitleLengthRule(120),
                        new PurchaseCardAssignmentCodeLengthRule(86400))));
    }
}
