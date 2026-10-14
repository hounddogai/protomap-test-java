package com.acme.finance.investor.commitment.forecast;

import java.util.List;

/** A rule a commitment summary must pass. Check returns its problems, or none. */
public interface CommitmentSummaryRule {
    List<String> check(CommitmentSummary item);
}
