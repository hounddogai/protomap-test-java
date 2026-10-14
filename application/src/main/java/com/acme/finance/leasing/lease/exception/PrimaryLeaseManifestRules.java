package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryLeaseManifestRules {
    private PrimaryLeaseManifestRules() {}

    public static PrimaryLeaseManifestValidator defaultPrimaryLeaseManifestValidator() {
        return new PrimaryLeaseManifestValidator(
                new ArrayList<>(List.of(
                        new PrimaryLeaseManifestAllowedNameRule(new ArrayList<>(List.of("default"))),
                        new PrimaryLeaseManifestRetriesRangeRule(16, 1000),
                        new PrimaryLeaseManifestNameLengthRule(255),
                        new PrimaryLeaseManifestEndsAtRangeRule(32, 80),
                        new PrimaryLeaseManifestRequiredNameRule("primary lease manifest needs an entry"),
                        new PrimaryLeaseManifestRequiredReviewerRule("primary lease manifest needs a value"))));
    }
}
