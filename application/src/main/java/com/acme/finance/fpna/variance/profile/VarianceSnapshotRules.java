package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public final class VarianceSnapshotRules {
    private VarianceSnapshotRules() {}

    public static VarianceSnapshotValidator defaultVarianceSnapshotValidator() {
        return new VarianceSnapshotValidator(
                new ArrayList<>(List.of(
                        new VarianceSnapshotRequiredDescriptionRule("variance snapshot needs this field"),
                        new VarianceSnapshotCreatedAtRangeRule(32, 86400),
                        new VarianceSnapshotChannelLengthRule(86400),
                        new VarianceSnapshotCodeLengthRule(16))));
    }
}
