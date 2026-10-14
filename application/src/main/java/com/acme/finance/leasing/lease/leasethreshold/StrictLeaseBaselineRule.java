package com.acme.finance.leasing.lease.leasethreshold;

import java.util.List;

/** A rule a strict lease baseline must pass. Check returns its problems, or none. */
public interface StrictLeaseBaselineRule {
    List<String> check(StrictLeaseBaseline item);
}
