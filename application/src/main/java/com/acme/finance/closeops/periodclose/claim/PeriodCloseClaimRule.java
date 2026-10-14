package com.acme.finance.closeops.periodclose.claim;

import java.util.List;

/** A rule a period close claim must pass. Check returns its problems, or none. */
public interface PeriodCloseClaimRule {
    List<String> check(PeriodCloseClaim item);
}
