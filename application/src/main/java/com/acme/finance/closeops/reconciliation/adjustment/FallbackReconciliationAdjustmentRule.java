package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.List;

/** A rule a fallback reconciliation adjustment must pass. Check returns its problems, or none. */
public interface FallbackReconciliationAdjustmentRule {
    List<String> check(FallbackReconciliationAdjustment item);
}
