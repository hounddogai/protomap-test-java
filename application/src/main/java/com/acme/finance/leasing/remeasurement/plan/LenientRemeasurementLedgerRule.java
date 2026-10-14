package com.acme.finance.leasing.remeasurement.plan;

import java.util.List;

/** A rule a lenient remeasurement ledger must pass. Check returns its problems, or none. */
public interface LenientRemeasurementLedgerRule {
    List<String> check(LenientRemeasurementLedger item);
}
