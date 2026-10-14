package com.acme.finance.cashmgmt.forecast.template;

import java.util.List;

/** A rule a scheduled forecast draft must pass. Check returns its problems, or none. */
public interface ScheduledForecastDraftRule {
    List<String> check(ScheduledForecastDraft item);
}
