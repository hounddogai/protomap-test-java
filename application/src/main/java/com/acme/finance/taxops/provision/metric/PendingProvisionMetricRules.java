package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;

public final class PendingProvisionMetricRules {
    private PendingProvisionMetricRules() {}

    public static PendingProvisionMetricValidator defaultPendingProvisionMetricValidator() {
        return new PendingProvisionMetricValidator(
                new ArrayList<>(List.of(
                        new PendingProvisionMetricRequiredNameRule("pending provision metric needs this field"),
                        new PendingProvisionMetricAllowedNameRule(new ArrayList<>(List.of("lenient"))),
                        new PendingProvisionMetricCodeLengthRule(86400),
                        new PendingProvisionMetricTimezoneLengthRule(32),
                        new PendingProvisionMetricEndsAtRangeRule(32, 32))));
    }
}
