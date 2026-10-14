package com.acme.finance.leasing.lease.leasethreshold;

import java.util.List;

/** A rule a lease request must pass. Check returns its problems, or none. */
public interface LeaseRequestRule {
    List<String> check(LeaseRequest item);
}
