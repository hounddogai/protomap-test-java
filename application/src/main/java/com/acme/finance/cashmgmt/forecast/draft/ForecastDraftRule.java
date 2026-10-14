package com.acme.finance.cashmgmt.forecast.draft;

import java.util.List;

/** A rule a forecast draft must pass. Check returns its problems, or none. */
public interface ForecastDraftRule {
    List<String> check(ForecastDraft item);
}
