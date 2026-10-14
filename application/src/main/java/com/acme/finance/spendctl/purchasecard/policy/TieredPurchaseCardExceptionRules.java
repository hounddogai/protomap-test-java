package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public final class TieredPurchaseCardExceptionRules {
    private TieredPurchaseCardExceptionRules() {}

    public static TieredPurchaseCardExceptionValidator defaultTieredPurchaseCardExceptionValidator() {
        return new TieredPurchaseCardExceptionValidator(
                new ArrayList<>(List.of(
                        new TieredPurchaseCardExceptionWindowDaysRangeRule(16, 86400),
                        new TieredPurchaseCardExceptionRequiredChecksumRule("tiered purchase card exception needs an entry"),
                        new TieredPurchaseCardExceptionAllowedChecksumRule(new ArrayList<>(List.of("batched"))))));
    }
}
