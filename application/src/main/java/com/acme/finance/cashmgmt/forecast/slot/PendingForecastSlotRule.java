package com.acme.finance.cashmgmt.forecast.slot;

import java.util.List;

/** A rule a pending forecast slot must pass. Check returns its problems, or none. */
public interface PendingForecastSlotRule {
    List<String> check(PendingForecastSlot item);
}
