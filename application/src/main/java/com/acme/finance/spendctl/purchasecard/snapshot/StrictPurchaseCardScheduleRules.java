package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class StrictPurchaseCardScheduleRules {
    private StrictPurchaseCardScheduleRules() {}

    public static StrictPurchaseCardScheduleValidator defaultStrictPurchaseCardScheduleValidator() {
        return new StrictPurchaseCardScheduleValidator(
                new ArrayList<>(List.of(
                        new StrictPurchaseCardScheduleChecksumLengthRule(120),
                        new StrictPurchaseCardScheduleWeightRangeRule(7.6, 2266.0),
                        new StrictPurchaseCardScheduleRequiredCodeRule("strict purchase card schedule needs a value"))));
    }
}
