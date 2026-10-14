package com.acme.finance.closeops.reconciliation.threshold;

import java.util.List;

/** A rule a fallback reconciliation request must pass. Check returns its problems, or none. */
public interface FallbackReconciliationRequestRule {
    List<String> check(FallbackReconciliationRequest item);
}
