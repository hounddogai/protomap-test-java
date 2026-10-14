package com.acme.finance.regreport.filing.ledger;

import java.util.List;

/** A rule a regional filing estimate must pass. Check returns its problems, or none. */
public interface RegionalFilingEstimateRule {
    List<String> check(RegionalFilingEstimate item);
}
