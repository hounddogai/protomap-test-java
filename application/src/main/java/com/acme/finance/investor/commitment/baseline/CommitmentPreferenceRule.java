package com.acme.finance.investor.commitment.baseline;

import java.util.List;

/** A rule a commitment preference must pass. Check returns its problems, or none. */
public interface CommitmentPreferenceRule {
    List<String> check(CommitmentPreference item);
}
