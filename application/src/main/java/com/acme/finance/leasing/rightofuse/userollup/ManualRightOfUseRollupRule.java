package com.acme.finance.leasing.rightofuse.userollup;

import java.util.List;

/** A rule a manual right of use rollup must pass. Check returns its problems, or none. */
public interface ManualRightOfUseRollupRule {
    List<String> check(ManualRightOfUseRollup item);
}
