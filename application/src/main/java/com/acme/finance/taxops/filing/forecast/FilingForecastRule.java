package com.acme.finance.taxops.filing.forecast;

import java.util.List;

/** A rule a filing forecast must pass. Check returns its problems, or none. */
public interface FilingForecastRule {
    List<String> check(FilingForecast item);
}
