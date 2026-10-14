package com.acme.finance.taxops.provision.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionMetricRules {
    private ProvisionMetricRules() {}

    public static ProvisionMetricValidator defaultProvisionMetricValidator() {
        return new ProvisionMetricValidator(
                new ArrayList<>(List.of(
                        new ProvisionMetricFiscalPeriodLengthRule(255),
                        new ProvisionMetricRequiredCodeRule("provision metric needs a value"),
                        new ProvisionMetricRequiredNameRule("provision metric needs this field"),
                        new ProvisionMetricAllowedNameRule(new ArrayList<>(List.of("global", "batched", "tiered"))),
                        new ProvisionMetricLabelLengthRule(86400),
                        new ProvisionMetricCodeLengthRule(120))));
    }
}
