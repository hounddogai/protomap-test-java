package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledCommitmentThresholdWorkflows {
    private ScheduledCommitmentThresholdWorkflows() {}

    public static ScheduledCommitmentThresholdManager newScheduledCommitmentThresholdManager(ScheduledCommitmentThresholdStore store, Clock clock, Registry flags) {
        return new ScheduledCommitmentThresholdManager(
                store,
                ScheduledCommitmentThresholdRules.defaultScheduledCommitmentThresholdValidator(),
                clock,
                new ArrayList<>(),
                ScheduledCommitmentThresholdEngines.defaultScheduledCommitmentThresholdEngine(flags));
    }
}
