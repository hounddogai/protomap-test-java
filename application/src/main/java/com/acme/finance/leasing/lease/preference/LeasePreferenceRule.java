package com.acme.finance.leasing.lease.preference;

import java.util.List;

/** A rule a lease preference must pass. Check returns its problems, or none. */
public interface LeasePreferenceRule {
    List<String> check(LeasePreference item);
}
