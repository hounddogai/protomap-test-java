package com.acme.finance.investor.commitment.digest;

import java.util.List;

/** A rule a commitment digest must pass. Check returns its problems, or none. */
public interface CommitmentDigestRule {
    List<String> check(CommitmentDigest item);
}
