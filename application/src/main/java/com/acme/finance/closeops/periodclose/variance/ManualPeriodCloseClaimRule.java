package com.acme.finance.closeops.periodclose.variance;

import java.util.List;

/** A rule a manual period close claim must pass. Check returns its problems, or none. */
public interface ManualPeriodCloseClaimRule {
    List<String> check(ManualPeriodCloseClaim item);
}
