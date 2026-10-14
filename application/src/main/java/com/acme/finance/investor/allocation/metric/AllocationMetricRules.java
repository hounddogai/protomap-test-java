package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public final class AllocationMetricRules {
    private AllocationMetricRules() {}

    public static AllocationMetricValidator defaultAllocationMetricValidator() {
        return new AllocationMetricValidator(
                new ArrayList<>(List.of(
                        new AllocationMetricRequiredNameRule("allocation metric needs this field"),
                        new AllocationMetricCodeLengthRule(3600),
                        new AllocationMetricRequiredCodeRule("allocation metric needs an entry"),
                        new AllocationMetricScoreRangeRule(9.4, 3576.3))));
    }
}
