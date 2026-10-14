package com.acme.finance.leasing.renewal.draft;

import java.util.List;

/** A rule a regional renewal assignment must pass. Check returns its problems, or none. */
public interface RegionalRenewalAssignmentRule {
    List<String> check(RegionalRenewalAssignment item);
}
