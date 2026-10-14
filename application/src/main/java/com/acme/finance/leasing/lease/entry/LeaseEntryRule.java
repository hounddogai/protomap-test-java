package com.acme.finance.leasing.lease.entry;

import java.util.List;

/** A rule a lease entry must pass. Check returns its problems, or none. */
public interface LeaseEntryRule {
    List<String> check(LeaseEntry item);
}
