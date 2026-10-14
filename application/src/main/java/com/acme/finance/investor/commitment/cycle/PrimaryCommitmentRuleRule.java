package com.acme.finance.investor.commitment.cycle;

import java.util.List;

/** A rule a primary commitment rule must pass. Check returns its problems, or none. */
public interface PrimaryCommitmentRuleRule {
    List<String> check(PrimaryCommitmentRule item);
}
