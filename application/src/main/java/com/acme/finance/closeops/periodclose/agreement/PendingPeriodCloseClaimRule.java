package com.acme.finance.closeops.periodclose.agreement;

import java.util.List;

/** A rule a pending period close claim must pass. Check returns its problems, or none. */
public interface PendingPeriodCloseClaimRule {
    List<String> check(PendingPeriodCloseClaim item);
}
