package com.acme.finance.taxops.nexus.schedule;

import java.util.ArrayList;
import java.util.List;

public final class PendingNexusMappingRules {
    private PendingNexusMappingRules() {}

    public static PendingNexusMappingValidator defaultPendingNexusMappingValidator() {
        return new PendingNexusMappingValidator(
                new ArrayList<>(List.of(
                        new PendingNexusMappingRequiredExternalRefRule("pending nexus mapping needs an entry"),
                        new PendingNexusMappingCodeLengthRule(80),
                        new PendingNexusMappingCodePrefixRule("ACM"),
                        new PendingNexusMappingReviewerLengthRule(255),
                        new PendingNexusMappingRequiredLabelRule("pending nexus mapping needs a value"),
                        new PendingNexusMappingThresholdRangeRule(0.4, 4109.1))));
    }
}
