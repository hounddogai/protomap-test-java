package com.acme.finance.leasing.lease.bundle;

import java.util.List;

/** A rule a lease batch must pass. Check returns its problems, or none. */
public interface LeaseBatchRule {
    List<String> check(LeaseBatch item);
}
