package com.acme.finance.investor.commitment.window;

import java.util.List;

/** A rule a commitment rule must pass. Check returns its problems, or none. */
public interface CommitmentRuleRule {
    List<String> check(CommitmentRule item);
}
