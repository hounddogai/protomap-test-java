package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public final class DistributionSnapshotRules {
    private DistributionSnapshotRules() {}

    public static DistributionSnapshotValidator defaultDistributionSnapshotValidator() {
        return new DistributionSnapshotValidator(
                new ArrayList<>(List.of(
                        new DistributionSnapshotRequiredTitleRule("distribution snapshot needs this field"),
                        new DistributionSnapshotTagsLimitRule(86400, new ArrayList<>()),
                        new DistributionSnapshotTitleLengthRule(3600),
                        new DistributionSnapshotCodeLengthRule(64),
                        new DistributionSnapshotArchivedGuardRule(64),
                        new DistributionSnapshotCodePrefixRule("REF"))));
    }
}
