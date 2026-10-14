package com.acme.finance.credit.collateral.baseline;

import java.util.ArrayList;
import java.util.List;

public final class CollateralCycleRules {
    private CollateralCycleRules() {}

    public static CollateralCycleValidator defaultCollateralCycleValidator() {
        return new CollateralCycleValidator(
                new ArrayList<>(List.of(
                        new CollateralCycleCodePrefixRule("REF"),
                        new CollateralCycleBatchSizeRangeRule(16, 32),
                        new CollateralCycleRequiredNameRule("collateral cycle needs this field"))));
    }
}
