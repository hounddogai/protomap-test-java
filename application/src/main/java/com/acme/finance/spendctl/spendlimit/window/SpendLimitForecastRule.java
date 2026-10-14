package com.acme.finance.spendctl.spendlimit.window;

import java.util.List;

/** A rule a spend limit forecast must pass. Check returns its problems, or none. */
public interface SpendLimitForecastRule {
    List<String> check(SpendLimitForecast item);
}
