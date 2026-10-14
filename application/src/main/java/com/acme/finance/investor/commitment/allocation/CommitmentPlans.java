package com.acme.finance.investor.commitment.allocation;

import java.util.HashMap;

public final class CommitmentPlans {
    private CommitmentPlans() {}

    /** Starts a commitment plan in status idle. */
    public static CommitmentPlan newCommitmentPlan(String code, String name) {
        return new CommitmentPlan(code, name, 0, "", 0, "", 0.0, 0.0, new HashMap<>(), "", CommitmentPlanStatus.IDLE);
    }
}
