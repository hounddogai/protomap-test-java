package com.acme.finance.leasing.lease.preference;

import java.util.List;

/** A rule a lease rule must pass. Check returns its problems, or none. */
public interface LeaseRuleRule {
    List<String> check(LeaseRule item);
}
