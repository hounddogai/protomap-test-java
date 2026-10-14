package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.List;

/** A rule a rolling forecast draft must pass. Check returns its problems, or none. */
public interface RollingForecastDraftRule {
    List<String> check(RollingForecastDraft item);
}
