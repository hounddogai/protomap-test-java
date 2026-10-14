package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedCommitmentMappingWorkflows {
    private CappedCommitmentMappingWorkflows() {}

    public static CappedCommitmentMappingWorkflow newCappedCommitmentMappingWorkflow(CappedCommitmentMappingStore store, Clock clock, Registry flags) {
        return new CappedCommitmentMappingWorkflow(
                store,
                CappedCommitmentMappingRules.defaultCappedCommitmentMappingValidator(),
                clock,
                new ArrayList<>(),
                CappedCommitmentMappingEngines.defaultCappedCommitmentMappingEngine(flags));
    }
}
