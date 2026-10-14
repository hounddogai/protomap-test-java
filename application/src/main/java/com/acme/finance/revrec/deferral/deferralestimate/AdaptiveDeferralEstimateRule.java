package com.acme.finance.revrec.deferral.deferralestimate;

import java.util.List;

/** A rule a adaptive deferral estimate must pass. Check returns its problems, or none. */
public interface AdaptiveDeferralEstimateRule {
    List<String> check(AdaptiveDeferralEstimate item);
}
