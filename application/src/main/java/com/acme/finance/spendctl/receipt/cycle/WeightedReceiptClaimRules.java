package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;

public final class WeightedReceiptClaimRules {
    private WeightedReceiptClaimRules() {}

    public static WeightedReceiptClaimValidator defaultWeightedReceiptClaimValidator() {
        return new WeightedReceiptClaimValidator(
                new ArrayList<>(List.of(
                        new WeightedReceiptClaimRequiredNameRule("weighted receipt claim needs this field"),
                        new WeightedReceiptClaimAllowedCodeRule(new ArrayList<>(List.of("global"))),
                        new WeightedReceiptClaimRequiredCodeRule("weighted receipt claim needs a value"))));
    }
}
