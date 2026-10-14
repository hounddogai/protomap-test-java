package com.acme.finance.revrec.deferral.tier;

import java.util.List;

/** A rule a capped deferral tier must pass. Check returns its problems, or none. */
public interface CappedDeferralTierRule {
    List<String> check(CappedDeferralTier item);
}
