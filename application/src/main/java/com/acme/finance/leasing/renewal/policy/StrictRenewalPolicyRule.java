package com.acme.finance.leasing.renewal.policy;

import java.util.List;

/** A rule a strict renewal policy must pass. Check returns its problems, or none. */
public interface StrictRenewalPolicyRule {
    List<String> check(StrictRenewalPolicy item);
}
