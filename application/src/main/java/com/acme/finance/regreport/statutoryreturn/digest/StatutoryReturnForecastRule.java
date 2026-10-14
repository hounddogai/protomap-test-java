package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.List;

/** A rule a statutory return forecast must pass. Check returns its problems, or none. */
public interface StatutoryReturnForecastRule {
    List<String> check(StatutoryReturnForecast item);
}
