package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.List;

/** A rule a strict forecast draft must pass. Check returns its problems, or none. */
public interface StrictForecastDraftRule {
    List<String> check(StrictForecastDraft item);
}
