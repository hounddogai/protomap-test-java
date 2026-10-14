package com.acme.finance.revrec.deferral.estimate;

import java.util.List;

/** A rule a deferral estimate must pass. Check returns its problems, or none. */
public interface DeferralEstimateRule {
    List<String> check(DeferralEstimate item);
}
