package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.List;

/** A rule a remeasurement draft must pass. Check returns its problems, or none. */
public interface RemeasurementDraftRule {
    List<String> check(RemeasurementDraft item);
}
