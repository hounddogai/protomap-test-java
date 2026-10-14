package com.acme.finance.closeops.reconciliation.bundle;

import java.util.List;

/** A rule a fallback reconciliation cycle must pass. Check returns its problems, or none. */
public interface FallbackReconciliationCycleRule {
    List<String> check(FallbackReconciliationCycle item);
}
