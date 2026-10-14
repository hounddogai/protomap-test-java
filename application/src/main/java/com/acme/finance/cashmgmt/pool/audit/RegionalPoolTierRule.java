package com.acme.finance.cashmgmt.pool.audit;

import java.util.List;

/** A rule a regional pool tier must pass. Check returns its problems, or none. */
public interface RegionalPoolTierRule {
    List<String> check(RegionalPoolTier item);
}
