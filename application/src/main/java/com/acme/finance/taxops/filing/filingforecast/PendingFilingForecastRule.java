package com.acme.finance.taxops.filing.filingforecast;

import java.util.List;

/** A rule a pending filing forecast must pass. Check returns its problems, or none. */
public interface PendingFilingForecastRule {
    List<String> check(PendingFilingForecast item);
}
