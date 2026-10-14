package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.List;

public final class CappedAllocationAdjustmentRules {
    private CappedAllocationAdjustmentRules() {}

    public static CappedAllocationAdjustmentValidator defaultCappedAllocationAdjustmentValidator() {
        return new CappedAllocationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new CappedAllocationAdjustmentPrincipalRangeRule(2.8, 173.1),
                        new CappedAllocationAdjustmentAllowedLabelRule(new ArrayList<>(List.of("lenient"))),
                        new CappedAllocationAdjustmentRequiredLabelRule("capped allocation adjustment needs an entry"),
                        new CappedAllocationAdjustmentGlAccountLengthRule(255),
                        new CappedAllocationAdjustmentSequenceRangeRule(16, 255),
                        new CappedAllocationAdjustmentLabelLengthRule(255))));
    }
}
