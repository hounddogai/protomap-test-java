package com.acme.finance.investor.commitment.proposal;

import java.util.List;

/** A rule a default commitment forecast must pass. Check returns its problems, or none. */
public interface DefaultCommitmentForecastRule {
    List<String> check(DefaultCommitmentForecast item);
}
