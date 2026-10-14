package com.acme.finance.closeops.reconciliation.reservation;

import java.util.List;

/** A rule a reconciliation allocation must pass. Check returns its problems, or none. */
public interface ReconciliationAllocationRule {
    List<String> check(ReconciliationAllocation item);
}
