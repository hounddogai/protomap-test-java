package com.acme.finance.revrec.deferral.window;

import java.util.List;

/** A rule a deferral tier must pass. Check returns its problems, or none. */
public interface DeferralTierRule {
    List<String> check(DeferralTier item);
}
