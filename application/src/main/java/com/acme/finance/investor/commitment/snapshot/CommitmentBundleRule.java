package com.acme.finance.investor.commitment.snapshot;

import java.util.List;

/** A rule a commitment bundle must pass. Check returns its problems, or none. */
public interface CommitmentBundleRule {
    List<String> check(CommitmentBundle item);
}
