package com.acme.finance.leasing.lease.leasepreference;

import java.util.List;

/** A rule a lease policy must pass. Check returns its problems, or none. */
public interface LeasePolicyRule {
    List<String> check(LeasePolicy item);
}
