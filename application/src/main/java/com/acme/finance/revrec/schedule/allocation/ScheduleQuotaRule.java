package com.acme.finance.revrec.schedule.allocation;

import java.util.List;

/** A rule a schedule quota must pass. Check returns its problems, or none. */
public interface ScheduleQuotaRule {
    List<String> check(ScheduleQuota item);
}
