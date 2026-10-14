package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseSlotRules {
    private RightOfUseSlotRules() {}

    public static RightOfUseSlotValidator defaultRightOfUseSlotValidator() {
        return new RightOfUseSlotValidator(
                new ArrayList<>(List.of(
                        new RightOfUseSlotRequiredSummaryRule("right of use slot needs a value"),
                        new RightOfUseSlotBatchSizeRangeRule(32, 120),
                        new RightOfUseSlotNameLengthRule(86400),
                        new RightOfUseSlotInterestRateRangeRule(2.1, 1877.7),
                        new RightOfUseSlotRequiredCodeRule("right of use slot needs a value"),
                        new RightOfUseSlotCostRangeRule(3.9, 2918.2))));
    }
}
