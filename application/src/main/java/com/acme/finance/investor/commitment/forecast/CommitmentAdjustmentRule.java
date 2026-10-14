package com.acme.finance.investor.commitment.forecast;

import java.util.List;

/** A rule a commitment adjustment must pass. Check returns its problems, or none. */
public interface CommitmentAdjustmentRule {
    List<String> check(CommitmentAdjustment item);
}
