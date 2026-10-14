package com.acme.finance.closeops.reconciliation.metric;

import java.util.List;

/** A rule a reconciliation override must pass. Check returns its problems, or none. */
public interface ReconciliationOverrideRule {
    List<String> check(ReconciliationOverride item);
}
