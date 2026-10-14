package com.acme.finance.investor.commitment.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryCommitmentAssignmentWorkflows {
    private PrimaryCommitmentAssignmentWorkflows() {}

    public static PrimaryCommitmentAssignmentDesk newPrimaryCommitmentAssignmentDesk(PrimaryCommitmentAssignmentStore store, Clock clock, Registry flags) {
        return new PrimaryCommitmentAssignmentDesk(
                store,
                PrimaryCommitmentAssignmentRules.defaultPrimaryCommitmentAssignmentValidator(),
                clock,
                new ArrayList<>(),
                PrimaryCommitmentAssignmentEngines.defaultPrimaryCommitmentAssignmentEngine(flags));
    }
}
