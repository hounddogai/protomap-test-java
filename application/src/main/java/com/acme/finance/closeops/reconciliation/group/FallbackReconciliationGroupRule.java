package com.acme.finance.closeops.reconciliation.group;

import java.util.List;

/** A rule a fallback reconciliation group must pass. Check returns its problems, or none. */
public interface FallbackReconciliationGroupRule {
    List<String> check(FallbackReconciliationGroup item);
}
