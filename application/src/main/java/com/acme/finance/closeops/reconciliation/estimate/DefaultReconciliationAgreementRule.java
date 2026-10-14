package com.acme.finance.closeops.reconciliation.estimate;

import java.util.List;

/** A rule a default reconciliation agreement must pass. Check returns its problems, or none. */
public interface DefaultReconciliationAgreementRule {
    List<String> check(DefaultReconciliationAgreement item);
}
