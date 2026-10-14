package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.List;

public final class NexusMetricRules {
    private NexusMetricRules() {}

    public static NexusMetricValidator defaultNexusMetricValidator() {
        return new NexusMetricValidator(
                new ArrayList<>(List.of(
                        new NexusMetricGlAccountLengthRule(32),
                        new NexusMetricCodeLengthRule(255),
                        new NexusMetricRequiredCodeRule("nexus metric needs a value"),
                        new NexusMetricAllowedLabelRule(new ArrayList<>()),
                        new NexusMetricDescriptionLengthRule(80))));
    }
}
