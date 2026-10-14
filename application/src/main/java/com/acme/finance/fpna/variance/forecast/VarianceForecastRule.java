package com.acme.finance.fpna.variance.forecast;

import java.util.List;

/** A rule a variance forecast must pass. Check returns its problems, or none. */
public interface VarianceForecastRule {
    List<String> check(VarianceForecast item);
}
