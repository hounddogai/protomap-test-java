package com.acme.finance.leasing.amortization.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationSnapshotRules {
    private AmortizationSnapshotRules() {}

    public static AmortizationSnapshotValidator defaultAmortizationSnapshotValidator() {
        return new AmortizationSnapshotValidator(
                new ArrayList<>(List.of(
                        new AmortizationSnapshotSequenceRangeRule(120, 86400),
                        new AmortizationSnapshotDiscountRangeRule(3.9, 1510.9),
                        new AmortizationSnapshotCodeLengthRule(80),
                        new AmortizationSnapshotRequiredChannelRule("amortization snapshot needs this field"),
                        new AmortizationSnapshotCodePrefixRule("ACM"))));
    }
}
