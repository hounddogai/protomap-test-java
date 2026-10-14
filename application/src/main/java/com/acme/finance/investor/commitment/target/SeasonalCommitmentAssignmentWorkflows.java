package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalCommitmentAssignmentWorkflows {
    private SeasonalCommitmentAssignmentWorkflows() {}

    public static SeasonalCommitmentAssignmentWorkflow newSeasonalCommitmentAssignmentWorkflow(SeasonalCommitmentAssignmentStore store, Clock clock) {
        return new SeasonalCommitmentAssignmentWorkflow(
                store,
                SeasonalCommitmentAssignmentRules.defaultSeasonalCommitmentAssignmentValidator(),
                clock,
                new ArrayList<>(),
                SeasonalCommitmentAssignmentEngines.defaultSeasonalCommitmentAssignmentEngine());
    }
}
