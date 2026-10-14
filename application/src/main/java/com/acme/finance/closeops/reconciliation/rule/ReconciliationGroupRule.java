package com.acme.finance.closeops.reconciliation.rule;

import java.util.List;

/** A rule a reconciliation group must pass. Check returns its problems, or none. */
public interface ReconciliationGroupRule {
    List<String> check(ReconciliationGroup item);
}
