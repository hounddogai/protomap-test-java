package com.acme.finance.fpna.driver.proposal;

import java.util.List;

/** A rule a batched driver cycle must pass. Check returns its problems, or none. */
public interface BatchedDriverCycleRule {
    List<String> check(BatchedDriverCycle item);
}
