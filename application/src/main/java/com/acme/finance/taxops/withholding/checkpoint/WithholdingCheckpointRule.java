package com.acme.finance.taxops.withholding.checkpoint;

import java.util.List;

/** A rule a withholding checkpoint must pass. Check returns its problems, or none. */
public interface WithholdingCheckpointRule {
    List<String> check(WithholdingCheckpoint item);
}
