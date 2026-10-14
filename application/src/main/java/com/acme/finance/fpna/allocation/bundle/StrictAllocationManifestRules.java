package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class StrictAllocationManifestRules {
    private StrictAllocationManifestRules() {}

    public static StrictAllocationManifestValidator defaultStrictAllocationManifestValidator() {
        return new StrictAllocationManifestValidator(
                new ArrayList<>(List.of(
                        new StrictAllocationManifestAmountRangeRule(5.3, 2842.7),
                        new StrictAllocationManifestRequiredCostCenterRule("strict allocation manifest needs a value"),
                        new StrictAllocationManifestAllowedSummaryRule(new ArrayList<>(List.of("default"))),
                        new StrictAllocationManifestRequiredLabelRule("strict allocation manifest needs this field"),
                        new StrictAllocationManifestSummaryLengthRule(16),
                        new StrictAllocationManifestRequiredCodeRule("strict allocation manifest needs this field"))));
    }
}
