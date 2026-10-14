package com.acme.finance.leasing.renewal.policy;

import java.util.List;

/** A rule a renewal estimate must pass. Check returns its problems, or none. */
public interface RenewalEstimateRule {
    List<String> check(RenewalEstimate item);
}
