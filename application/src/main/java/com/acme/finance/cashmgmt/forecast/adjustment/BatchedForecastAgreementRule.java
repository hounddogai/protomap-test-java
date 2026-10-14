package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.List;

/** A rule a batched forecast agreement must pass. Check returns its problems, or none. */
public interface BatchedForecastAgreementRule {
    List<String> check(BatchedForecastAgreement item);
}
