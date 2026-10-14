package com.acme.finance.leasing.remeasurement.quota;

import java.util.List;

/** A rule a remeasurement quota must pass. Check returns its problems, or none. */
public interface RemeasurementQuotaRule {
    List<String> check(RemeasurementQuota item);
}
