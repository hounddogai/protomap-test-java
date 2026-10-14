package com.acme.finance.leasing.renewal.review;

import java.util.List;

/** A rule a adaptive renewal profile must pass. Check returns its problems, or none. */
public interface AdaptiveRenewalProfileRule {
    List<String> check(AdaptiveRenewalProfile item);
}
