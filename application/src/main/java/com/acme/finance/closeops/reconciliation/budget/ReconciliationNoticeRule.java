package com.acme.finance.closeops.reconciliation.budget;

import java.util.List;

/** A rule a reconciliation notice must pass. Check returns its problems, or none. */
public interface ReconciliationNoticeRule {
    List<String> check(ReconciliationNotice item);
}
