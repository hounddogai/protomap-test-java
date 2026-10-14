package com.acme.finance.leasing.lease.leaseplan;

import java.util.List;

/** A rule a regional lease plan must pass. Check returns its problems, or none. */
public interface RegionalLeasePlanRule {
    List<String> check(RegionalLeasePlan item);
}
