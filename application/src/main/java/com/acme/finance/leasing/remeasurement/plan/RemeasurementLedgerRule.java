package com.acme.finance.leasing.remeasurement.plan;

import java.util.List;

/** A rule a remeasurement ledger must pass. Check returns its problems, or none. */
public interface RemeasurementLedgerRule {
    List<String> check(RemeasurementLedger item);
}
