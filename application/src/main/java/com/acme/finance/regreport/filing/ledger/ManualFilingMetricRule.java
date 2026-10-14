package com.acme.finance.regreport.filing.ledger;

import java.util.List;

/** A rule a manual filing metric must pass. Check returns its problems, or none. */
public interface ManualFilingMetricRule {
    List<String> check(ManualFilingMetric item);
}
