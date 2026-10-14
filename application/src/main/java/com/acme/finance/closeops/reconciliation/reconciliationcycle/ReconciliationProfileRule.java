package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.List;

/** A rule a reconciliation profile must pass. Check returns its problems, or none. */
public interface ReconciliationProfileRule {
    List<String> check(ReconciliationProfile item);
}
