package com.acme.finance.leasing.lease.leaseplan;

import java.util.List;

/** A rule a weighted lease rule must pass. Check returns its problems, or none. */
public interface WeightedLeaseRuleRule {
    List<String> check(WeightedLeaseRule item);
}
