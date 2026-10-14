package com.acme.finance.taxops.provision.schedule;

import java.util.List;

/** A rule a provision schedule must pass. Check returns its problems, or none. */
public interface ProvisionScheduleRule {
    List<String> check(ProvisionSchedule item);
}
