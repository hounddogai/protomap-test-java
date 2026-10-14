package com.acme.finance.taxops.taxlot.group;

import java.util.List;

/** A rule a tax lot forecast must pass. Check returns its problems, or none. */
public interface TaxLotForecastRule {
    List<String> check(TaxLotForecast item);
}
