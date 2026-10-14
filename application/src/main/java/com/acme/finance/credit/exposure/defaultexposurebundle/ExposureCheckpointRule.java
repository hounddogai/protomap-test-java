package com.acme.finance.credit.exposure.defaultexposurebundle;

import java.util.List;

/** A rule a exposure checkpoint must pass. Check returns its problems, or none. */
public interface ExposureCheckpointRule {
    List<String> check(ExposureCheckpoint item);
}
