package com.acme.finance.leasing.lease.leasethreshold;

import java.util.List;

/** A rule a strict lease cycle must pass. Check returns its problems, or none. */
public interface StrictLeaseCycleRule {
    List<String> check(StrictLeaseCycle item);
}
