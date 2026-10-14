package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryPurchaseCardScheduleRules {
    private PrimaryPurchaseCardScheduleRules() {}

    public static PrimaryPurchaseCardScheduleValidator defaultPrimaryPurchaseCardScheduleValidator() {
        return new PrimaryPurchaseCardScheduleValidator(
                new ArrayList<>(List.of(
                        new PrimaryPurchaseCardScheduleAllowedCodeRule(
                                new ArrayList<>(List.of("regional", "lenient", "rolling"))),
                        new PrimaryPurchaseCardScheduleRequiredNotesRule("primary purchase card schedule needs this field"),
                        new PrimaryPurchaseCardScheduleCodeLengthRule(80),
                        new PrimaryPurchaseCardScheduleCodePrefixRule("Q"))));
    }
}
