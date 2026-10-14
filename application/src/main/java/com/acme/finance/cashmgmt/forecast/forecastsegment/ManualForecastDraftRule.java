package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.List;

/** A rule a manual forecast draft must pass. Check returns its problems, or none. */
public interface ManualForecastDraftRule {
    List<String> check(ManualForecastDraft item);
}
