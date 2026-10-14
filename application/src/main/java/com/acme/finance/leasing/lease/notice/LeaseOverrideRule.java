package com.acme.finance.leasing.lease.notice;

import java.util.List;

/** A rule a lease override must pass. Check returns its problems, or none. */
public interface LeaseOverrideRule {
    List<String> check(LeaseOverride item);
}
