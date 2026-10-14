package com.acme.finance.revrec.deferral.review;

import java.util.List;

/** A rule a primary deferral tier must pass. Check returns its problems, or none. */
public interface PrimaryDeferralTierRule {
    List<String> check(PrimaryDeferralTier item);
}
