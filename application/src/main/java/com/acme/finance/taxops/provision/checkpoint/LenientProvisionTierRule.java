package com.acme.finance.taxops.provision.checkpoint;

import java.util.List;

/** A rule a lenient provision tier must pass. Check returns its problems, or none. */
public interface LenientProvisionTierRule {
    List<String> check(LenientProvisionTier item);
}
