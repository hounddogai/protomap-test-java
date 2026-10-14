package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledExposureSnapshotRules {
    private ScheduledExposureSnapshotRules() {}

    public static ScheduledExposureSnapshotValidator defaultScheduledExposureSnapshotValidator() {
        return new ScheduledExposureSnapshotValidator(
                new ArrayList<>(List.of(
                        new ScheduledExposureSnapshotInterestRateRangeRule(7.4, 2168.8),
                        new ScheduledExposureSnapshotUpdatedAtRangeRule(16, 32),
                        new ScheduledExposureSnapshotCodeLengthRule(64),
                        new ScheduledExposureSnapshotOwnerIdLengthRule(120),
                        new ScheduledExposureSnapshotRequiredFiscalPeriodRule("scheduled exposure snapshot needs an entry"),
                        new ScheduledExposureSnapshotRequiredOwnerIdRule("scheduled exposure snapshot needs a value"))));
    }
}
