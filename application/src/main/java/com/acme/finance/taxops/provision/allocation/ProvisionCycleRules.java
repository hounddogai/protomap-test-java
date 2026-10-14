package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionCycleRules {
    private ProvisionCycleRules() {}

    public static ProvisionCycleValidator defaultProvisionCycleValidator() {
        return new ProvisionCycleValidator(
                new ArrayList<>(List.of(
                        new ProvisionCycleLabelLengthRule(120),
                        new ProvisionCycleRequiredLabelRule("provision cycle needs a value"),
                        new ProvisionCycleAllowedLabelRule(new ArrayList<>(List.of("manual", "fallback"))),
                        new ProvisionCycleRequiredCodeRule("provision cycle needs a value"),
                        new ProvisionCycleMarginRangeRule(0.4, 1584.6))));
    }
}
