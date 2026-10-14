package com.acme.finance.closeops.reconciliation.threshold;

import java.util.List;

/** A rule a reconciliation slot must pass. Check returns its problems, or none. */
public interface ReconciliationSlotRule {
    List<String> check(ReconciliationSlot item);
}
