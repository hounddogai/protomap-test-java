package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardCycleRules {
    private PurchaseCardCycleRules() {}

    public static PurchaseCardCycleValidator defaultPurchaseCardCycleValidator() {
        return new PurchaseCardCycleValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardCycleAllowedNameRule(new ArrayList<>(List.of("legacy", "manual", "regional"))),
                        new PurchaseCardCycleRequiredPhoneRule("purchase card cycle needs a value"),
                        new PurchaseCardCycleRateRangeRule(7.4, 2178.9),
                        new PurchaseCardCycleCodePrefixRule("OPS"),
                        new PurchaseCardCycleCodeLengthRule(86400),
                        new PurchaseCardCycleChecksumLengthRule(80))));
    }
}
