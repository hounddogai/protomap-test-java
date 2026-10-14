package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public final class CappedDeferralCheckpointRules {
    private CappedDeferralCheckpointRules() {}

    public static CappedDeferralCheckpointValidator defaultCappedDeferralCheckpointValidator() {
        return new CappedDeferralCheckpointValidator(
                new ArrayList<>(List.of(
                        new CappedDeferralCheckpointMinimumRangeRule(4.0, 4481.4),
                        new CappedDeferralCheckpointRequiredCodeRule("capped deferral checkpoint needs this field"),
                        new CappedDeferralCheckpointChannelLengthRule(1000),
                        new CappedDeferralCheckpointGraceDaysRangeRule(64, 255),
                        new CappedDeferralCheckpointTitleLengthRule(32),
                        new CappedDeferralCheckpointRequiredRegionRule("capped deferral checkpoint needs an entry"))));
    }
}
