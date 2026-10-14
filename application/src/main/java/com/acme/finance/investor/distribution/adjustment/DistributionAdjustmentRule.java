package com.acme.finance.investor.distribution.adjustment;

import java.util.List;

/** A rule a distribution adjustment must pass. Check returns its problems, or none. */
public interface DistributionAdjustmentRule {
    List<String> check(DistributionAdjustment item);
}
