package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.List;

/** A rule a fallback reconciliation draft must pass. Check returns its problems, or none. */
public interface FallbackReconciliationDraftRule {
    List<String> check(FallbackReconciliationDraft item);
}
