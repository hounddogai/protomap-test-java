package com.acme.finance.leasing.renewal.review;

import java.util.ArrayList;
import java.util.List;

public final class PendingRenewalCheckpointRules {
    private PendingRenewalCheckpointRules() {}

    public static PendingRenewalCheckpointValidator defaultPendingRenewalCheckpointValidator() {
        return new PendingRenewalCheckpointValidator(
                new ArrayList<>(List.of(
                        new PendingRenewalCheckpointCreatedAtRangeRule(16, 80),
                        new PendingRenewalCheckpointRequiredLocaleRule("pending renewal checkpoint needs this field"),
                        new PendingRenewalCheckpointRequiredSegmentRule("pending renewal checkpoint needs this field"),
                        new PendingRenewalCheckpointSequenceRangeRule(32, 255),
                        new PendingRenewalCheckpointRequiredNameRule("pending renewal checkpoint needs an entry"))));
    }
}
