package com.acme.finance.investor.nav.navcheckpoint;

import java.util.List;

/** A rule a nav forecast must pass. Check returns its problems, or none. */
public interface NavForecastRule {
    List<String> check(NavForecast item);
}
