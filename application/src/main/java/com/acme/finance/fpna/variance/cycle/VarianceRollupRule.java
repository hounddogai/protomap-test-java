package com.acme.finance.fpna.variance.cycle;

import java.util.List;

/** A rule a variance rollup must pass. Check returns its problems, or none. */
public interface VarianceRollupRule {
    List<String> check(VarianceRollup item);
}
