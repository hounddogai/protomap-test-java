package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionEstimateRules {
    private ProvisionEstimateRules() {}

    public static ProvisionEstimateValidator defaultProvisionEstimateValidator() {
        return new ProvisionEstimateValidator(
                new ArrayList<>(List.of(
                        new ProvisionEstimateEndsAtRangeRule(16, 120),
                        new ProvisionEstimateRequiredCodeRule("provision estimate needs this field"),
                        new ProvisionEstimateRequiredLabelRule("provision estimate needs this field"),
                        new ProvisionEstimateCodeLengthRule(255),
                        new ProvisionEstimateLabelLengthRule(32),
                        new ProvisionEstimateCodePrefixRule("OPS"))));
    }
}
