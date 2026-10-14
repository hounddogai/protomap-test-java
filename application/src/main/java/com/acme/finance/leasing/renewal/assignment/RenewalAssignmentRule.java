package com.acme.finance.leasing.renewal.assignment;

import java.util.List;

/** A rule a renewal assignment must pass. Check returns its problems, or none. */
public interface RenewalAssignmentRule {
    List<String> check(RenewalAssignment item);
}
