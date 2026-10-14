package com.acme.finance.revrec.deferral.tier;

import java.util.List;

/** A rule a scheduled deferral adjustment must pass. Check returns its problems, or none. */
public interface ScheduledDeferralAdjustmentRule {
    List<String> check(ScheduledDeferralAdjustment item);
}
