package com.acme.finance.leasing.remeasurement.template;

import java.util.List;

/** A rule a remeasurement batch must pass. Check returns its problems, or none. */
public interface RemeasurementBatchRule {
    List<String> check(RemeasurementBatch item);
}
