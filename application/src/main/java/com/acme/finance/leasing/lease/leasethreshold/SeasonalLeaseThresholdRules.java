package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalLeaseThresholdRules {
    private SeasonalLeaseThresholdRules() {}

    public static SeasonalLeaseThresholdValidator defaultSeasonalLeaseThresholdValidator() {
        return new SeasonalLeaseThresholdValidator(
                new ArrayList<>(List.of(
                        new SeasonalLeaseThresholdCodeLengthRule(16),
                        new SeasonalLeaseThresholdSegmentLengthRule(120),
                        new SeasonalLeaseThresholdRequiredLabelRule("seasonal lease threshold needs this field"),
                        new SeasonalLeaseThresholdRequiredSegmentRule("seasonal lease threshold needs an entry"))));
    }
}
