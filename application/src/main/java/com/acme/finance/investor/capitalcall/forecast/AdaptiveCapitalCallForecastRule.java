package com.acme.finance.investor.capitalcall.forecast;

import java.util.List;

/** A rule a adaptive capital call forecast must pass. Check returns its problems, or none. */
public interface AdaptiveCapitalCallForecastRule {
    List<String> check(AdaptiveCapitalCallForecast item);
}
