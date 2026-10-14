package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.List;

/** A rule a primary sweep tier must pass. Check returns its problems, or none. */
public interface PrimarySweepTierRule {
    List<String> check(PrimarySweepTier item);
}
