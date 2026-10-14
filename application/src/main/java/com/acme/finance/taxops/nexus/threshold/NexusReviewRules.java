package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public final class NexusReviewRules {
    private NexusReviewRules() {}

    public static NexusReviewValidator defaultNexusReviewValidator() {
        return new NexusReviewValidator(
                new ArrayList<>(List.of(
                        new NexusReviewCodeLengthRule(64),
                        new NexusReviewSegmentLengthRule(32),
                        new NexusReviewCeilingRangeRule(8.1, 3479.6),
                        new NexusReviewNameLengthRule(120),
                        new NexusReviewRequiredSegmentRule("nexus review needs this field"))));
    }
}
