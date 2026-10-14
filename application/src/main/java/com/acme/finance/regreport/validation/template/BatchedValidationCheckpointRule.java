package com.acme.finance.regreport.validation.template;

import java.util.List;

/** A rule a batched validation checkpoint must pass. Check returns its problems, or none. */
public interface BatchedValidationCheckpointRule {
    List<String> check(BatchedValidationCheckpoint item);
}
