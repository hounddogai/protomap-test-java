package com.acme.finance.leasing.renewal.tier;

import java.util.List;

/** A rule a renewal tier must pass. Check returns its problems, or none. */
public interface RenewalTierRule {
    List<String> check(RenewalTier item);
}
