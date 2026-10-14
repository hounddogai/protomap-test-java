package com.acme.finance.fpna.driver.cycle;

import java.util.List;

/** A rule a driver checkpoint must pass. Check returns its problems, or none. */
public interface DriverCheckpointRule {
    List<String> check(DriverCheckpoint item);
}
