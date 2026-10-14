package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public final class DistributionEntryRules {
    private DistributionEntryRules() {}

    public static DistributionEntryValidator defaultDistributionEntryValidator() {
        return new DistributionEntryValidator(
                new ArrayList<>(List.of(
                        new DistributionEntryApprovedGuardRule(64),
                        new DistributionEntryNotesLengthRule(86400),
                        new DistributionEntryCodeLengthRule(80),
                        new DistributionEntryAttemptsRangeRule(64, 255),
                        new DistributionEntryTitleLengthRule(86400))));
    }
}
