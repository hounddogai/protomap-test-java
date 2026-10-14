package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.List;

/** A rule a cash position forecast must pass. Check returns its problems, or none. */
public interface CashPositionForecastRule {
    List<String> check(CashPositionForecast item);
}
