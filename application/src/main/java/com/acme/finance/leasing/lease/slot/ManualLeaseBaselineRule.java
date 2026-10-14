package com.acme.finance.leasing.lease.slot;

import java.util.List;

/** A rule a manual lease baseline must pass. Check returns its problems, or none. */
public interface ManualLeaseBaselineRule {
    List<String> check(ManualLeaseBaseline item);
}
