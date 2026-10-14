package com.acme.finance.investor.commitment.forecast;

import java.util.List;

/** A rule a commitment forecast must pass. Check returns its problems, or none. */
public interface CommitmentForecastRule {
    List<String> check(CommitmentForecast item);
}
