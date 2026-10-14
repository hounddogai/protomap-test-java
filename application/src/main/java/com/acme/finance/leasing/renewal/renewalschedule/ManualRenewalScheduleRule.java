package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.List;

/** A rule a manual renewal schedule must pass. Check returns its problems, or none. */
public interface ManualRenewalScheduleRule {
    List<String> check(ManualRenewalSchedule item);
}
