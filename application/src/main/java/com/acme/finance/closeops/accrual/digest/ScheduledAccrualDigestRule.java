package com.acme.finance.closeops.accrual.digest;

import java.util.List;

/** A rule a scheduled accrual digest must pass. Check returns its problems, or none. */
public interface ScheduledAccrualDigestRule {
    List<String> check(ScheduledAccrualDigest item);
}
