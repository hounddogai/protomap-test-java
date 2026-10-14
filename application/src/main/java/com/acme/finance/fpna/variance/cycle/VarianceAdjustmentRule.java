package com.acme.finance.fpna.variance.cycle;

import java.util.List;

/** A rule a variance adjustment must pass. Check returns its problems, or none. */
public interface VarianceAdjustmentRule {
    List<String> check(VarianceAdjustment item);
}
