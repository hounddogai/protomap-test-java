package com.acme.finance.investor.commitment.digest;

import java.util.List;

/** A rule a commitment variance must pass. Check returns its problems, or none. */
public interface CommitmentVarianceRule {
    List<String> check(CommitmentVariance item);
}
