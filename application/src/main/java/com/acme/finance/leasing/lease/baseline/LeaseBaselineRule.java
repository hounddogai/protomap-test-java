package com.acme.finance.leasing.lease.baseline;

import java.util.List;

/** A rule a lease baseline must pass. Check returns its problems, or none. */
public interface LeaseBaselineRule {
    List<String> check(LeaseBaseline item);
}
