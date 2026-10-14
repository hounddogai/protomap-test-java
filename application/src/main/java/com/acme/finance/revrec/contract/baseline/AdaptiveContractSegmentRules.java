package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveContractSegmentRules {
    private AdaptiveContractSegmentRules() {}

    public static AdaptiveContractSegmentValidator defaultAdaptiveContractSegmentValidator() {
        return new AdaptiveContractSegmentValidator(
                new ArrayList<>(List.of(
                        new AdaptiveContractSegmentAllowedCodeRule(new ArrayList<>(List.of("rolling", "scheduled"))),
                        new AdaptiveContractSegmentRequiredCodeRule("adaptive contract segment needs this field"),
                        new AdaptiveContractSegmentRequiredNotesRule("adaptive contract segment needs an entry"),
                        new AdaptiveContractSegmentRequiredLabelRule("adaptive contract segment needs an entry"),
                        new AdaptiveContractSegmentThresholdRangeRule(0.1, 1657.4))));
    }
}
