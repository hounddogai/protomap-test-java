package com.acme.finance.closeops.consolidation.metric;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationMetricRules {
    private ConsolidationMetricRules() {}

    public static ConsolidationMetricValidator defaultConsolidationMetricValidator() {
        return new ConsolidationMetricValidator(
                new ArrayList<>(List.of(
                        new ConsolidationMetricPriorityRangeRule(255, 3600),
                        new ConsolidationMetricAttemptsRangeRule(255, 86400),
                        new ConsolidationMetricCodePrefixRule("Q"))));
    }
}
