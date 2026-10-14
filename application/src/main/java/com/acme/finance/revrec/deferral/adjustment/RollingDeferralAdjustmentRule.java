package com.acme.finance.revrec.deferral.adjustment;

import java.util.List;

/** A rule a rolling deferral adjustment must pass. Check returns its problems, or none. */
public interface RollingDeferralAdjustmentRule {
    List<String> check(RollingDeferralAdjustment item);
}
