package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.List;

/** A rule a fallback renewal policy must pass. Check returns its problems, or none. */
public interface FallbackRenewalPolicyRule {
    List<String> check(FallbackRenewalPolicy item);
}
