package com.acme.finance.credit.exposure.threshold;

import java.util.List;

/** A rule a exposure rollup must pass. Check returns its problems, or none. */
public interface ExposureRollupRule {
    List<String> check(ExposureRollup item);
}
