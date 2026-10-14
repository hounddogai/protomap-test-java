package com.acme.finance.leasing.rightofuse.useplan;

import java.util.List;

/** A rule a batched right of use tier must pass. Check returns its problems, or none. */
public interface BatchedRightOfUseTierRule {
    List<String> check(BatchedRightOfUseTier item);
}
