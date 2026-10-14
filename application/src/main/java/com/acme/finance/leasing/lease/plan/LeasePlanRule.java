package com.acme.finance.leasing.lease.plan;

import java.util.List;

/** A rule a lease plan must pass. Check returns its problems, or none. */
public interface LeasePlanRule {
    List<String> check(LeasePlan item);
}
