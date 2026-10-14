package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public final class TieredAmortizationSnapshotRules {
    private TieredAmortizationSnapshotRules() {}

    public static TieredAmortizationSnapshotValidator defaultTieredAmortizationSnapshotValidator() {
        return new TieredAmortizationSnapshotValidator(
                new ArrayList<>(List.of(
                        new TieredAmortizationSnapshotNameLengthRule(80),
                        new TieredAmortizationSnapshotRequiredNameRule("tiered amortization snapshot needs an entry"),
                        new TieredAmortizationSnapshotAllowedNameRule(new ArrayList<>()),
                        new TieredAmortizationSnapshotApprovalLimitRangeRule(0.6, 2522.2))));
    }
}
