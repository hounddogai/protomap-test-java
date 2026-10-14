package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalCommitmentWindowWorkflows {
    private GlobalCommitmentWindowWorkflows() {}

    public static GlobalCommitmentWindowWorkflow newGlobalCommitmentWindowWorkflow(GlobalCommitmentWindowStore store, Clock clock) {
        return new GlobalCommitmentWindowWorkflow(
                store,
                GlobalCommitmentWindowRules.defaultGlobalCommitmentWindowValidator(),
                clock,
                new ArrayList<>());
    }
}
