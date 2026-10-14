package com.acme.finance.closeops.reconciliation.rule;

import java.util.List;

/** A rule a reconciliation draft must pass. Check returns its problems, or none. */
public interface ReconciliationDraftRule {
    List<String> check(ReconciliationDraft item);
}
