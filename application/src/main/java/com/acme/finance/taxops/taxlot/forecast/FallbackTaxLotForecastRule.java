package com.acme.finance.taxops.taxlot.forecast;

import java.util.List;

/** A rule a fallback tax lot forecast must pass. Check returns its problems, or none. */
public interface FallbackTaxLotForecastRule {
    List<String> check(FallbackTaxLotForecast item);
}
