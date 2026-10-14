package com.acme.finance.fpna.allocation.summary;

import java.util.ArrayList;
import java.util.List;

public final class RollingAllocationSummaryRules {
    private RollingAllocationSummaryRules() {}

    public static RollingAllocationSummaryValidator defaultRollingAllocationSummaryValidator() {
        return new RollingAllocationSummaryValidator(
                new ArrayList<>(List.of(
                        new RollingAllocationSummaryRequiredReviewerRule("rolling allocation summary needs an entry"),
                        new RollingAllocationSummaryRequiredLabelRule("rolling allocation summary needs an entry"),
                        new RollingAllocationSummaryCodePrefixRule("REF"),
                        new RollingAllocationSummaryTenorDaysRangeRule(32, 255),
                        new RollingAllocationSummaryLabelLengthRule(1000),
                        new RollingAllocationSummaryRequiredCodeRule("rolling allocation summary needs a value"))));
    }
}
