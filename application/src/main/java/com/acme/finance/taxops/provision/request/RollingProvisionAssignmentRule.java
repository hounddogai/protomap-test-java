package com.acme.finance.taxops.provision.request;

import java.util.List;

/** A rule a rolling provision assignment must pass. Check returns its problems, or none. */
public interface RollingProvisionAssignmentRule {
    List<String> check(RollingProvisionAssignment item);
}
