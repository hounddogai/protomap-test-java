package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.List;

/** A rule a right of use checkpoint must pass. Check returns its problems, or none. */
public interface RightOfUseCheckpointRule {
    List<String> check(RightOfUseCheckpoint item);
}
