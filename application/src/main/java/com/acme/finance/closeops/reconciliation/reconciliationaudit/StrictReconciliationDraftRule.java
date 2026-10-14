package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.List;

/** A rule a strict reconciliation draft must pass. Check returns its problems, or none. */
public interface StrictReconciliationDraftRule {
    List<String> check(StrictReconciliationDraft item);
}
