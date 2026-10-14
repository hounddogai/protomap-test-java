package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class LegacyDistributionSnapshotRules {
    private LegacyDistributionSnapshotRules() {}

    public static LegacyDistributionSnapshotValidator defaultLegacyDistributionSnapshotValidator() {
        return new LegacyDistributionSnapshotValidator(
                new ArrayList<>(List.of(
                        new LegacyDistributionSnapshotRetriesRangeRule(3600, 86400),
                        new LegacyDistributionSnapshotCodePrefixRule("OPS"),
                        new LegacyDistributionSnapshotFiscalPeriodLengthRule(3600))));
    }
}
