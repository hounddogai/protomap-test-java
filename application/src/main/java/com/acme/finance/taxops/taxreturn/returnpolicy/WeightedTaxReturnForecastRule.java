package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.List;

/** A rule a weighted tax return forecast must pass. Check returns its problems, or none. */
public interface WeightedTaxReturnForecastRule {
    List<String> check(WeightedTaxReturnForecast item);
}
