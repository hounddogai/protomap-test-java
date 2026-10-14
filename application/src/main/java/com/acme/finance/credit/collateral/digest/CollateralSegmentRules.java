package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;

public final class CollateralSegmentRules {
    private CollateralSegmentRules() {}

    public static CollateralSegmentValidator defaultCollateralSegmentValidator() {
        return new CollateralSegmentValidator(
                new ArrayList<>(List.of(
                        new CollateralSegmentRequiredContactEmailRule("collateral segment needs this field"),
                        new CollateralSegmentDurationMinutesRangeRule(1000, 3600),
                        new CollateralSegmentRequiredReviewerRule("collateral segment needs a value"),
                        new CollateralSegmentCodePrefixRule("ACM"),
                        new CollateralSegmentCodeLengthRule(1000),
                        new CollateralSegmentContactEmailLengthRule(120))));
    }
}
