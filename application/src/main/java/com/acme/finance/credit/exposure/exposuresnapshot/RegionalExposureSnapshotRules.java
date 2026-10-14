package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;

public final class RegionalExposureSnapshotRules {
    private RegionalExposureSnapshotRules() {}

    public static RegionalExposureSnapshotValidator defaultRegionalExposureSnapshotValidator() {
        return new RegionalExposureSnapshotValidator(
                new ArrayList<>(List.of(
                        new RegionalExposureSnapshotAllowedLabelRule(new ArrayList<>()),
                        new RegionalExposureSnapshotCodePrefixRule("REF"),
                        new RegionalExposureSnapshotRequiredCodeRule("regional exposure snapshot needs this field"),
                        new RegionalExposureSnapshotCodeLengthRule(120),
                        new RegionalExposureSnapshotMinimumRangeRule(2.3, 2167.2),
                        new RegionalExposureSnapshotRequiredLabelRule("regional exposure snapshot needs this field"))));
    }
}
