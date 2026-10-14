package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class LenientCollateralTargetRules {
    private LenientCollateralTargetRules() {}

    public static LenientCollateralTargetValidator defaultLenientCollateralTargetValidator() {
        return new LenientCollateralTargetValidator(
                new ArrayList<>(List.of(
                        new LenientCollateralTargetBatchSizeRangeRule(1000, 86400),
                        new LenientCollateralTargetAmountRangeRule(6.2, 1665.2),
                        new LenientCollateralTargetRequiredFiscalPeriodRule("lenient collateral target needs this field"),
                        new LenientCollateralTargetRequiredNameRule("lenient collateral target needs a value"))));
    }
}
