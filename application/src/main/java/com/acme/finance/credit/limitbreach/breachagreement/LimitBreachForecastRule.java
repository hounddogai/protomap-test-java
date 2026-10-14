package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.List;

/** A rule a limit breach forecast must pass. Check returns its problems, or none. */
public interface LimitBreachForecastRule {
    List<String> check(LimitBreachForecast item);
}
