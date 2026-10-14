package com.acme.finance.credit.creditline.milestone;

import java.util.List;

/** A rule a pending credit line snapshot must pass. Check returns its problems, or none. */
public interface PendingCreditLineSnapshotRule {
    List<String> check(PendingCreditLineSnapshot item);
}
