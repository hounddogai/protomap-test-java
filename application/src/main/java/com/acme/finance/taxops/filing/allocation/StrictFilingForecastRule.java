package com.acme.finance.taxops.filing.allocation;

import java.util.List;

/** A rule a strict filing forecast must pass. Check returns its problems, or none. */
public interface StrictFilingForecastRule {
    List<String> check(StrictFilingForecast item);
}
