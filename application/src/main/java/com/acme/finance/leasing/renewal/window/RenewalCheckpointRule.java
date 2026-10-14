package com.acme.finance.leasing.renewal.window;

import java.util.List;

/** A rule a renewal checkpoint must pass. Check returns its problems, or none. */
public interface RenewalCheckpointRule {
    List<String> check(RenewalCheckpoint item);
}
