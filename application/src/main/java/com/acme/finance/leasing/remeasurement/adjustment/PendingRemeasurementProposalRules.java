package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class PendingRemeasurementProposalRules {
    private PendingRemeasurementProposalRules() {}

    public static PendingRemeasurementProposalValidator defaultPendingRemeasurementProposalValidator() {
        return new PendingRemeasurementProposalValidator(
                new ArrayList<>(List.of(
                        new PendingRemeasurementProposalCreatedAtRangeRule(80, 80),
                        new PendingRemeasurementProposalAllowedTitleRule(new ArrayList<>(List.of("manual", "weighted"))),
                        new PendingRemeasurementProposalCodeLengthRule(64),
                        new PendingRemeasurementProposalCodePrefixRule("X"),
                        new PendingRemeasurementProposalRequiredTitleRule("pending remeasurement proposal needs this field"),
                        new PendingRemeasurementProposalTimezoneLengthRule(80))));
    }
}
