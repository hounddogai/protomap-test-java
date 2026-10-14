package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.List;

/** A rule a global renewal policy must pass. Check returns its problems, or none. */
public interface GlobalRenewalPolicyRule {
    List<String> check(GlobalRenewalPolicy item);
}
