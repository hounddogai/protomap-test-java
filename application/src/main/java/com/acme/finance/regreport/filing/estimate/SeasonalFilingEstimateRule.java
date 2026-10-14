package com.acme.finance.regreport.filing.estimate;

import java.util.List;

/** A rule a seasonal filing estimate must pass. Check returns its problems, or none. */
public interface SeasonalFilingEstimateRule {
    List<String> check(SeasonalFilingEstimate item);
}
