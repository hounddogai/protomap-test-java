package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AccrualBundleRules {
    private AccrualBundleRules() {}

    public static AccrualBundleValidator defaultAccrualBundleValidator() {
        return new AccrualBundleValidator(
                new ArrayList<>(List.of(
                        new AccrualBundleAllowedCodeRule(new ArrayList<>()),
                        new AccrualBundleEntityCodeLengthRule(255),
                        new AccrualBundleBatchSizeRangeRule(120, 86400),
                        new AccrualBundleVersionRangeRule(64, 86400))));
    }
}
