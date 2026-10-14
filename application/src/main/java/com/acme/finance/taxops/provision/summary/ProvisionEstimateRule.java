package com.acme.finance.taxops.provision.summary;

import java.util.List;

/** A rule a provision estimate must pass. Check returns its problems, or none. */
public interface ProvisionEstimateRule {
    List<String> check(ProvisionEstimate item);
}
