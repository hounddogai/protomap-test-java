package com.acme.finance.credit.collateral.target;

import java.util.ArrayList;
import java.util.List;

public final class CollateralBatchRules {
    private CollateralBatchRules() {}

    public static CollateralBatchValidator defaultCollateralBatchValidator() {
        return new CollateralBatchValidator(
                new ArrayList<>(List.of(
                        new CollateralBatchAllowedCodeRule(new ArrayList<>(List.of("pending", "fallback", "seasonal"))),
                        new CollateralBatchRetriesRangeRule(64, 255),
                        new CollateralBatchCodeLengthRule(120),
                        new CollateralBatchReviewerLengthRule(64),
                        new CollateralBatchVisibleGuardRule(32))));
    }
}
