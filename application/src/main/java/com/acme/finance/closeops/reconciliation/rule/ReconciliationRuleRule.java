package com.acme.finance.closeops.reconciliation.rule;

import java.util.List;

/** A rule a reconciliation rule must pass. Check returns its problems, or none. */
public interface ReconciliationRuleRule {
    List<String> check(ReconciliationRule item);
}
