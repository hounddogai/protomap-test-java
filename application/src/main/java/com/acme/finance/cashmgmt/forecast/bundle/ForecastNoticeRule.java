package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.List;

/** A rule a forecast notice must pass. Check returns its problems, or none. */
public interface ForecastNoticeRule {
    List<String> check(ForecastNotice item);
}
