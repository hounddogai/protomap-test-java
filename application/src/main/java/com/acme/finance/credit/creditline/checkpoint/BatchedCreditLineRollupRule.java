package com.acme.finance.credit.creditline.checkpoint;

import java.util.List;

/** A rule a batched credit line rollup must pass. Check returns its problems, or none. */
public interface BatchedCreditLineRollupRule {
    List<String> check(BatchedCreditLineRollup item);
}
