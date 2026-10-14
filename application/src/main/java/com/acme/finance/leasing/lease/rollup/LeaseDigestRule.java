package com.acme.finance.leasing.lease.rollup;

import java.util.List;

/** A rule a lease digest must pass. Check returns its problems, or none. */
public interface LeaseDigestRule {
    List<String> check(LeaseDigest item);
}
