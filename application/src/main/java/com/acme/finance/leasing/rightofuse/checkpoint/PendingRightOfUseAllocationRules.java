package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class PendingRightOfUseAllocationRules {
    private PendingRightOfUseAllocationRules() {}

    public static PendingRightOfUseAllocationValidator defaultPendingRightOfUseAllocationValidator() {
        return new PendingRightOfUseAllocationValidator(
                new ArrayList<>(List.of(
                        new PendingRightOfUseAllocationCeilingRangeRule(0.7, 1041.1),
                        new PendingRightOfUseAllocationTitleLengthRule(120),
                        new PendingRightOfUseAllocationCodePrefixRule("OPS"),
                        new PendingRightOfUseAllocationRequiredTitleRule("pending right of use allocation needs an entry"),
                        new PendingRightOfUseAllocationRatioRangeRule(3.8, 3110.9))));
    }
}
