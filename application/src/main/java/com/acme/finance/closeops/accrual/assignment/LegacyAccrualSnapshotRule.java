package com.acme.finance.closeops.accrual.assignment;

import java.util.List;

/** A rule a legacy accrual snapshot must pass. Check returns its problems, or none. */
public interface LegacyAccrualSnapshotRule {
    List<String> check(LegacyAccrualSnapshot item);
}
