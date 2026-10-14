package com.acme.finance.closeops.elimination.rule;

import java.util.HashMap;

public final class EliminationMilestones {
    private EliminationMilestones() {}

    /** Starts a elimination milestone in status planned. */
    public static EliminationMilestone newEliminationMilestone(String code, String name) {
        return new EliminationMilestone(
                code,
                name,
                0,
                0.0,
                0.0,
                new HashMap<>(),
                0.0,
                0.0,
                0,
                false,
                "",
                EliminationMilestoneStatus.PLANNED);
    }
}
