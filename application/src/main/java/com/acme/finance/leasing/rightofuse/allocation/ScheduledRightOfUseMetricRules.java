package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledRightOfUseMetricRules {
    private ScheduledRightOfUseMetricRules() {}

    public static ScheduledRightOfUseMetricValidator defaultScheduledRightOfUseMetricValidator() {
        return new ScheduledRightOfUseMetricValidator(
                new ArrayList<>(List.of(
                        new ScheduledRightOfUseMetricNameLengthRule(1000),
                        new ScheduledRightOfUseMetricCodeLengthRule(255),
                        new ScheduledRightOfUseMetricWeightRangeRule(0.0, 337.0),
                        new ScheduledRightOfUseMetricRequiredCodeRule("scheduled right of use metric needs an entry"),
                        new ScheduledRightOfUseMetricCodePrefixRule("OPS"))));
    }
}
