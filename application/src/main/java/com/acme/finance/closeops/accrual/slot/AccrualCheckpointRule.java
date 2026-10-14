package com.acme.finance.closeops.accrual.slot;

import java.util.List;

/** A rule a accrual checkpoint must pass. Check returns its problems, or none. */
public interface AccrualCheckpointRule {
    List<String> check(AccrualCheckpoint item);
}
