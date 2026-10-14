package com.acme.finance.leasing.remeasurement.proposal;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementProposalRules {
    private RemeasurementProposalRules() {}

    public static RemeasurementProposalValidator defaultRemeasurementProposalValidator() {
        return new RemeasurementProposalValidator(
                new ArrayList<>(List.of(
                        new RemeasurementProposalDurationMinutesRangeRule(1000, 1000),
                        new RemeasurementProposalRequiredCountryRule("remeasurement proposal needs an entry"),
                        new RemeasurementProposalAllowedCodeRule(new ArrayList<>(List.of("default", "strict"))),
                        new RemeasurementProposalRequiredNameRule("remeasurement proposal needs an entry"),
                        new RemeasurementProposalCapacityRangeRule(16, 86400),
                        new RemeasurementProposalSegmentLengthRule(16))));
    }
}
