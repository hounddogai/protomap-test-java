package com.acme.finance.regreport.filing.score;

import java.util.List;

/** A rule a filing estimate must pass. Check returns its problems, or none. */
public interface FilingEstimateRule {
    List<String> check(FilingEstimate item);
}
