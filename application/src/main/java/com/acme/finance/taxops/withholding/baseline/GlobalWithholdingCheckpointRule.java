package com.acme.finance.taxops.withholding.baseline;

import java.util.List;

/** A rule a global withholding checkpoint must pass. Check returns its problems, or none. */
public interface GlobalWithholdingCheckpointRule {
    List<String> check(GlobalWithholdingCheckpoint item);
}
