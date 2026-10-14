package com.acme.finance.cashmgmt.forecast.template;

import java.util.List;

/** A rule a scheduled forecast group must pass. Check returns its problems, or none. */
public interface ScheduledForecastGroupRule {
    List<String> check(ScheduledForecastGroup item);
}
