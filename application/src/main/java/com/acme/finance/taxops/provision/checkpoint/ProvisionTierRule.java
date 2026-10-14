package com.acme.finance.taxops.provision.checkpoint;

import java.util.List;

/** A rule a provision tier must pass. Check returns its problems, or none. */
public interface ProvisionTierRule {
    List<String> check(ProvisionTier item);
}
