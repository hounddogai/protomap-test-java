package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.List;

/** A rule a capped schedule quota must pass. Check returns its problems, or none. */
public interface CappedScheduleQuotaRule {
    List<String> check(CappedScheduleQuota item);
}
