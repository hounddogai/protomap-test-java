package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.List;

/** A rule a primary forecast agreement must pass. Check returns its problems, or none. */
public interface PrimaryForecastAgreementRule {
    List<String> check(PrimaryForecastAgreement item);
}
