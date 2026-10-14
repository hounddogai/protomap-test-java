package com.acme.finance.leasing.lease.rule;

import java.util.List;

/** A rule a default lease rule must pass. Check returns its problems, or none. */
public interface DefaultLeaseRuleRule {
    List<String> check(DefaultLeaseRule item);
}
