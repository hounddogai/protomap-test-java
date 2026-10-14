package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultCommitmentThresholdWorkflows {
    private DefaultCommitmentThresholdWorkflows() {}

    public static DefaultCommitmentThresholdService newDefaultCommitmentThresholdService(DefaultCommitmentThresholdStore store, Clock clock) {
        return new DefaultCommitmentThresholdService(
                store,
                DefaultCommitmentThresholdRules.defaultDefaultCommitmentThresholdValidator(),
                clock,
                new ArrayList<>(),
                DefaultCommitmentThresholdEngines.defaultDefaultCommitmentThresholdEngine());
    }
}
