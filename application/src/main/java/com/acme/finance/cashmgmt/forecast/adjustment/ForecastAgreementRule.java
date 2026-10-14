package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.List;

/** A rule a forecast agreement must pass. Check returns its problems, or none. */
public interface ForecastAgreementRule {
    List<String> check(ForecastAgreement item);
}
