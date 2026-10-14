package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.List;

/** A rule a scheduled renewal assignment must pass. Check returns its problems, or none. */
public interface ScheduledRenewalAssignmentRule {
    List<String> check(ScheduledRenewalAssignment item);
}
