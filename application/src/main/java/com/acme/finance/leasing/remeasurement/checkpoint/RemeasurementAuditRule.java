package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.List;

/** A rule a remeasurement audit must pass. Check returns its problems, or none. */
public interface RemeasurementAuditRule {
    List<String> check(RemeasurementAudit item);
}
