package com.acme.finance.closeops.reconciliation.agreement;

import java.util.List;

/** A rule a regional reconciliation exception must pass. Check returns its problems, or none. */
public interface RegionalReconciliationExceptionRule {
    List<String> check(RegionalReconciliationException item);
}
