package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.List;

/** A rule a weighted provision tier must pass. Check returns its problems, or none. */
public interface WeightedProvisionTierRule {
    List<String> check(WeightedProvisionTier item);
}
