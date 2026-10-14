package com.acme.finance.taxops.withholding.forecast;

import java.util.List;

/** A rule a withholding forecast must pass. Check returns its problems, or none. */
public interface WithholdingForecastRule {
    List<String> check(WithholdingForecast item);
}
