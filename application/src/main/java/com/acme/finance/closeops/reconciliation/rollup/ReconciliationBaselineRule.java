package com.acme.finance.closeops.reconciliation.rollup;

import java.util.List;

/** A rule a reconciliation baseline must pass. Check returns its problems, or none. */
public interface ReconciliationBaselineRule {
    List<String> check(ReconciliationBaseline item);
}
