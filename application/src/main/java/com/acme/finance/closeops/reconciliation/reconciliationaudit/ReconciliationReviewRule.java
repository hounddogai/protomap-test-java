package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.List;

/** A rule a reconciliation review must pass. Check returns its problems, or none. */
public interface ReconciliationReviewRule {
    List<String> check(ReconciliationReview item);
}
