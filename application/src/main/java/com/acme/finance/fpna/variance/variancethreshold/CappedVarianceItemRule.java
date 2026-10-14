package com.acme.finance.fpna.variance.variancethreshold;

import java.util.List;

/** A rule a capped variance item must pass. Check returns its problems, or none. */
public interface CappedVarianceItemRule {
    List<String> check(CappedVarianceItem item);
}
