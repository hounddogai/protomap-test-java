package com.acme.finance.closeops.reconciliation.rollup;

import java.util.List;

/** A rule a reconciliation variance must pass. Check returns its problems, or none. */
public interface ReconciliationVarianceRule {
    List<String> check(ReconciliationVariance item);
}
