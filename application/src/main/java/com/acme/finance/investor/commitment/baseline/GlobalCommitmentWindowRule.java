package com.acme.finance.investor.commitment.baseline;

import java.util.List;

/** A rule a global commitment window must pass. Check returns its problems, or none. */
public interface GlobalCommitmentWindowRule {
    List<String> check(GlobalCommitmentWindow item);
}
