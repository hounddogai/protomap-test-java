package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.List;

/** A rule a rolling cash position forecast must pass. Check returns its problems, or none. */
public interface RollingCashPositionForecastRule {
    List<String> check(RollingCashPositionForecast item);
}
