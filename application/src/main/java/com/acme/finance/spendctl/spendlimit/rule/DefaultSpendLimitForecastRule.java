package com.acme.finance.spendctl.spendlimit.rule;

import java.util.List;

/** A rule a default spend limit forecast must pass. Check returns its problems, or none. */
public interface DefaultSpendLimitForecastRule {
    List<String> check(DefaultSpendLimitForecast item);
}
