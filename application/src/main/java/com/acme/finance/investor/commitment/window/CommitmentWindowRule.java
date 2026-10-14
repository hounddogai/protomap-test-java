package com.acme.finance.investor.commitment.window;

import java.util.List;

/** A rule a commitment window must pass. Check returns its problems, or none. */
public interface CommitmentWindowRule {
    List<String> check(CommitmentWindow item);
}
