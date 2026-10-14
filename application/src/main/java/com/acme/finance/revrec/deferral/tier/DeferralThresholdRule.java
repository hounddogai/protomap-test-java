package com.acme.finance.revrec.deferral.tier;

import java.util.List;

/** A rule a deferral threshold must pass. Check returns its problems, or none. */
public interface DeferralThresholdRule {
    List<String> check(DeferralThreshold item);
}
