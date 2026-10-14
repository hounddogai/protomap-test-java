package com.acme.finance.investor.distribution.estimate;

import java.util.ArrayList;
import java.util.List;

public final class ManualDistributionAllocationRules {
    private ManualDistributionAllocationRules() {}

    public static ManualDistributionAllocationValidator defaultManualDistributionAllocationValidator() {
        return new ManualDistributionAllocationValidator(
                new ArrayList<>(List.of(
                        new ManualDistributionAllocationArchivedGuardRule(1000),
                        new ManualDistributionAllocationTimezoneLengthRule(120),
                        new ManualDistributionAllocationAllowedNameRule(new ArrayList<>()),
                        new ManualDistributionAllocationCodeLengthRule(16),
                        new ManualDistributionAllocationNameLengthRule(255))));
    }
}
