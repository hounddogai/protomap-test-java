package com.acme.finance.taxops.filing.estimate;

import java.util.List;

/** A rule a global filing forecast must pass. Check returns its problems, or none. */
public interface GlobalFilingForecastRule {
    List<String> check(GlobalFilingForecast item);
}
