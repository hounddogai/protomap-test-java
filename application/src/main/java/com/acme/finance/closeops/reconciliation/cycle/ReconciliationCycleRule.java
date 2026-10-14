package com.acme.finance.closeops.reconciliation.cycle;

import java.util.List;

/** A rule a reconciliation cycle must pass. Check returns its problems, or none. */
public interface ReconciliationCycleRule {
    List<String> check(ReconciliationCycle item);
}
