package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.List;

/** A rule a remeasurement override must pass. Check returns its problems, or none. */
public interface RemeasurementOverrideRule {
    List<String> check(RemeasurementOverride item);
}
