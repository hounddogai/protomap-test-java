package com.acme.finance.taxops.withholding.profile;

import java.util.List;

/** A rule a withholding rollup must pass. Check returns its problems, or none. */
public interface WithholdingRollupRule {
    List<String> check(WithholdingRollup item);
}
