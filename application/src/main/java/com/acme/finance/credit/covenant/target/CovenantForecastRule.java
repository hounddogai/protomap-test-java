package com.acme.finance.credit.covenant.target;

import java.util.List;

/** A rule a covenant forecast must pass. Check returns its problems, or none. */
public interface CovenantForecastRule {
    List<String> check(CovenantForecast item);
}
