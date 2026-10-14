package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalCommitmentAssignmentWorkflows {
    private RegionalCommitmentAssignmentWorkflows() {}

    public static RegionalCommitmentAssignmentService newRegionalCommitmentAssignmentService(RegionalCommitmentAssignmentStore store, Clock clock) {
        return new RegionalCommitmentAssignmentService(
                store,
                RegionalCommitmentAssignmentRules.defaultRegionalCommitmentAssignmentValidator(),
                clock,
                new ArrayList<>());
    }
}
