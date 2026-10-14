package com.acme.finance.closeops.accrual.policy;

import java.util.List;

/** A rule a accrual snapshot must pass. Check returns its problems, or none. */
public interface AccrualSnapshotRule {
    List<String> check(AccrualSnapshot item);
}
