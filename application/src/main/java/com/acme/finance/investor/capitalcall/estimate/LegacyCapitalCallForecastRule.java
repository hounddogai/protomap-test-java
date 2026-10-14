package com.acme.finance.investor.capitalcall.estimate;

import java.util.List;

/** A rule a legacy capital call forecast must pass. Check returns its problems, or none. */
public interface LegacyCapitalCallForecastRule {
    List<String> check(LegacyCapitalCallForecast item);
}
