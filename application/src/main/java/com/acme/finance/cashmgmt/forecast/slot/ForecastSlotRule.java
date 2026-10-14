package com.acme.finance.cashmgmt.forecast.slot;

import java.util.List;

/** A rule a forecast slot must pass. Check returns its problems, or none. */
public interface ForecastSlotRule {
    List<String> check(ForecastSlot item);
}
