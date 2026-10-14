package com.acme.finance.investor.capitalcall.tier;

import java.util.List;

/** A rule a capital call forecast must pass. Check returns its problems, or none. */
public interface CapitalCallForecastRule {
    List<String> check(CapitalCallForecast item);
}
