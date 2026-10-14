package com.acme.finance.leasing.lease.bundle;

import java.util.List;

/** A rule a lease bundle must pass. Check returns its problems, or none. */
public interface LeaseBundleRule {
    List<String> check(LeaseBundle item);
}
