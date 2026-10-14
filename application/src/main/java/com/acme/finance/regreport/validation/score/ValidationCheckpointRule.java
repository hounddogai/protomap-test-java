package com.acme.finance.regreport.validation.score;

import java.util.List;

/** A rule a validation checkpoint must pass. Check returns its problems, or none. */
public interface ValidationCheckpointRule {
    List<String> check(ValidationCheckpoint item);
}
