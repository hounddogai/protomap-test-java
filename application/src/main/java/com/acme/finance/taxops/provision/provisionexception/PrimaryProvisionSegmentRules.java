package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryProvisionSegmentRules {
    private PrimaryProvisionSegmentRules() {}

    public static PrimaryProvisionSegmentValidator defaultPrimaryProvisionSegmentValidator() {
        return new PrimaryProvisionSegmentValidator(
                new ArrayList<>(List.of(
                        new PrimaryProvisionSegmentTitleLengthRule(16),
                        new PrimaryProvisionSegmentRequiredCodeRule("primary provision segment needs an entry"),
                        new PrimaryProvisionSegmentCodePrefixRule("REF"),
                        new PrimaryProvisionSegmentRequiredLocaleRule("primary provision segment needs an entry"),
                        new PrimaryProvisionSegmentCreatedAtRangeRule(32, 64))));
    }
}
