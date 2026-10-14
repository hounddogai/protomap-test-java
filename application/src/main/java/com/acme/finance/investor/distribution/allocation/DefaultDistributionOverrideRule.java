package com.acme.finance.investor.distribution.allocation;

import java.util.List;

/** A rule a default distribution override must pass. Check returns its problems, or none. */
public interface DefaultDistributionOverrideRule {
    List<String> check(DefaultDistributionOverride item);
}
