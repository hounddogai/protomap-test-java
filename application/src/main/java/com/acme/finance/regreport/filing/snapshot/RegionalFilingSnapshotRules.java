package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class RegionalFilingSnapshotRules {
    private RegionalFilingSnapshotRules() {}

    public static RegionalFilingSnapshotValidator defaultRegionalFilingSnapshotValidator() {
        return new RegionalFilingSnapshotValidator(
                new ArrayList<>(List.of(
                        new RegionalFilingSnapshotRequiredContactEmailRule("regional filing snapshot needs an entry"),
                        new RegionalFilingSnapshotOwnerIdLengthRule(3600),
                        new RegionalFilingSnapshotRequiredOwnerIdRule("regional filing snapshot needs this field"),
                        new RegionalFilingSnapshotRequiredCodeRule("regional filing snapshot needs this field"))));
    }
}
