package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionClaimRules {
    private CashPositionClaimRules() {}

    public static CashPositionClaimValidator defaultCashPositionClaimValidator() {
        return new CashPositionClaimValidator(
                new ArrayList<>(List.of(
                        new CashPositionClaimBatchSizeRangeRule(16, 64),
                        new CashPositionClaimExposureRangeRule(1.5, 458.5),
                        new CashPositionClaimRequiredLabelRule("cash position claim needs an entry"),
                        new CashPositionClaimCodePrefixRule("ACM"),
                        new CashPositionClaimDiscountRangeRule(4.1, 470.6))));
    }
}
