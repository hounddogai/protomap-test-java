package com.acme.finance.leasing.renewal.summary;

import java.util.List;

/** A rule a batched renewal schedule must pass. Check returns its problems, or none. */
public interface BatchedRenewalScheduleRule {
    List<String> check(BatchedRenewalSchedule item);
}
