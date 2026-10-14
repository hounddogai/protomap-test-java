package com.acme.finance.closeops.reconciliation.rollup;

import java.util.List;

/** A rule a reconciliation rollup must pass. Check returns its problems, or none. */
public interface ReconciliationRollupRule {
    List<String> check(ReconciliationRollup item);
}
