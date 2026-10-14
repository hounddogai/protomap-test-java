package com.acme.finance.leasing.lease.leasepreference;

import java.util.List;

/** A rule a rolling lease preference must pass. Check returns its problems, or none. */
public interface RollingLeasePreferenceRule {
    List<String> check(RollingLeasePreference item);
}
