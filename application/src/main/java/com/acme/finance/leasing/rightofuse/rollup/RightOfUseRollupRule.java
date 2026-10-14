package com.acme.finance.leasing.rightofuse.rollup;

import java.util.List;

/** A rule a right of use rollup must pass. Check returns its problems, or none. */
public interface RightOfUseRollupRule {
    List<String> check(RightOfUseRollup item);
}
