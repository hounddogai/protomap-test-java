package com.acme.finance.revrec.deferral.tier;

import java.util.List;

/** A rule a deferral adjustment must pass. Check returns its problems, or none. */
public interface DeferralAdjustmentRule {
    List<String> check(DeferralAdjustment item);
}
