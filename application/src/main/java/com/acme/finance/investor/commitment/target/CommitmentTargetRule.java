package com.acme.finance.investor.commitment.target;

import java.util.List;

/** A rule a commitment target must pass. Check returns its problems, or none. */
public interface CommitmentTargetRule {
    List<String> check(CommitmentTarget item);
}
