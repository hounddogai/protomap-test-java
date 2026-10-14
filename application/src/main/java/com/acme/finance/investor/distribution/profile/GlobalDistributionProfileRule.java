package com.acme.finance.investor.distribution.profile;

import java.util.List;

/** A rule a global distribution profile must pass. Check returns its problems, or none. */
public interface GlobalDistributionProfileRule {
    List<String> check(GlobalDistributionProfile item);
}
