package com.acme.finance.taxops.taxreturn.group;

import java.util.List;

/** A rule a tax return forecast must pass. Check returns its problems, or none. */
public interface TaxReturnForecastRule {
    List<String> check(TaxReturnForecast item);
}
