package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public final class WeightedAmortizationSnapshotRules {
    private WeightedAmortizationSnapshotRules() {}

    public static WeightedAmortizationSnapshotValidator defaultWeightedAmortizationSnapshotValidator() {
        return new WeightedAmortizationSnapshotValidator(
                new ArrayList<>(List.of(
                        new WeightedAmortizationSnapshotPinnedGuardRule(255),
                        new WeightedAmortizationSnapshotCountryLengthRule(80),
                        new WeightedAmortizationSnapshotNameLengthRule(3600))));
    }
}
